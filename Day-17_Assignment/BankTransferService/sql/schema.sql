create database if not exists bank_transfer_db;
use bank_transfer_db;
create table if not exists account(account_id int primary key, account_name varchar(100) not null, balance decimal(15,2) not null, check(balance>=0)) engine=innodb;
insert ignore into account values(101,'Priya',10000),(102,'Anu',5000);
select * from account;
