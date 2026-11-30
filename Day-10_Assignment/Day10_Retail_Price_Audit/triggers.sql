-- Day 10 - Retail Price Change Audit (MySQL 8.4 LTS)
create database if not exists retail_price_audit;
use retail_price_audit;

-- Run once in a fresh assignment schema.
create table product_price (
    product_id int primary key,
    product_name varchar(100) not null,
    cost decimal(10,2) not null check (cost >= 0),
    price decimal(10,2) not null,
    check (price >= cost)
) engine=innodb;

create table price_audit (
    audit_id int auto_increment primary key,
    product_id int not null,
    old_price decimal(10,2) not null,
    new_price decimal(10,2) not null,
    changed_by varchar(288) not null,
    changed_at timestamp(6) not null default current_timestamp(6)
) engine=innodb;

insert into product_price values
(101, 'Rice', 40, 55),
(102, 'Milk', 25, 35),
(103, 'Bread', 20, 30),
(104, 'Sugar', 35, 45),
(105, 'Oil', 100, 130);

delimiter //

create trigger trg_validate_price
before update on product_price
for each row
begin
    if new.price < new.cost then
        signal sqlstate '45000'
        set message_text = 'Selling price cannot be below cost';
    end if;
end//

create trigger trg_price_audit
after update on product_price
for each row
begin
    if old.price <> new.price then
        insert into price_audit
        (product_id, old_price, new_price, changed_by, changed_at)
        values (new.product_id, old.price, new.price, user(), current_timestamp(6));
    end if;
end//

delimiter ;
