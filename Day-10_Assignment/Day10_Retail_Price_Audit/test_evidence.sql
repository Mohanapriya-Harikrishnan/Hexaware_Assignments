
use retail_price_audit;
set autocommit = 1;

-- Test 1: Initial records. Expected: 5 products, 0 audit rows.
select * from product_price order by product_id;
select * from price_audit;

-- Test 2: Single-row update. Expected: one audit row (101, 55, 60).
update product_price set price = 60 where product_id = 101;
select * from price_audit order by audit_id;

-- Test 3: Multi-row update. Expected: two additional audit rows:
-- (102, 35, 40), (103, 30, 35). Total audit rows: 3.
update product_price set price = price + 5 where product_id in (102, 103);
select * from price_audit order by audit_id;

-- Test 4: No price change. Expected: audit count remains 3.
update product_price set price = price where product_id = 101;
select count(*) as audit_count from price_audit;

-- Test 5: Invalid single-row update.
-- A test procedure catches the expected error so the script can continue.
delimiter //
create procedure test_invalid_price()
begin
    declare exit handler for sqlstate '45000'
    begin
        get diagnostics condition 1 @error_message = message_text;
        select 'PASS: invalid update rejected' as result, @error_message as error_message;
    end;
    update product_price set price = 30 where product_id = 101;
    select 'FAIL: invalid update accepted' as result;
end//

-- Test 6: Mixed valid/invalid multi-row update.
-- 104 would become 50 (valid), 105 would become 90 (invalid).
-- InnoDB rolls back the entire failed statement, including audit inserts.
create procedure test_invalid_multi_update()
begin
    declare exit handler for sqlstate '45000'
    begin
        get diagnostics condition 1 @error_message = message_text;
        select 'PASS: multi-row update rejected' as result, @error_message as error_message;
    end;
    update product_price
    set price = case when product_id = 104 then 50 else 90 end
    where product_id in (104, 105)
    order by product_id;
    select 'FAIL: invalid multi-row update accepted' as result;
end//
delimiter ;

call test_invalid_price();
-- Expected: error message Selling price cannot be below cost; price stays 60.
select product_id, cost, price from product_price where product_id = 101;
select count(*) as audit_count from price_audit;

call test_invalid_multi_update();
-- Expected: 104 stays 45, 105 stays 130; audit count remains 3.
select product_id, cost, price from product_price where product_id in (104, 105);
select count(*) as audit_count from price_audit;

drop procedure test_invalid_price;
drop procedure test_invalid_multi_update;

-- Test 7: List triggers from information_schema.
select trigger_name, event_manipulation, event_object_table, action_timing
from information_schema.triggers
where trigger_schema = database()
order by action_timing desc;
-- Expected: trg_validate_price (BEFORE UPDATE), trg_price_audit (AFTER UPDATE).

-- Final evidence: expected prices 60, 40, 35, 45, 130.
select * from product_price order by product_id;
select * from price_audit order by audit_id;
