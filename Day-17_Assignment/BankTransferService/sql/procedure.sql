use bank_transfer_db;
drop procedure if exists sp_transfer;
delimiter //
create procedure sp_transfer(in p_from int,in p_to int,in p_amount decimal(15,2))
begin
 declare exit handler for sqlexception begin rollback; resignal; end;
 start transaction;
 if p_from is null or p_to is null or p_from=p_to or p_amount is null or p_amount<=0 then signal sqlstate '45000' set message_text='Invalid transfer'; end if;
 update account set balance=balance-p_amount where account_id=p_from and balance>=p_amount;
 if row_count()<>1 then signal sqlstate '45000' set message_text='Sender missing or insufficient balance'; end if;
 update account set balance=balance+p_amount where account_id=p_to;
 if row_count()<>1 then signal sqlstate '45000' set message_text='Receiver missing'; end if;
 commit;
end //
delimiter ;
