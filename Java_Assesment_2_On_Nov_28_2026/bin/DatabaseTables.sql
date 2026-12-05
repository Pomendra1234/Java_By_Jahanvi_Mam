create database SmartParkingLotDatabase;
use SmartParkingLotDatabase;
create table Vehicle(
registration_No int primary key not null,
vehicleType varchar(5)  check (vehicleType='Bike' or vehicleType='Car' or vehicleType='SUV') NOT NULL
);


create table ParkingSlot(
parkingfloor int,
parkinglotno int,
registrationNo int Unique not null,
Primary key(parkinglotno,parkingfloor)
);

create table ParkingRecord(
parkinglotno int not null,
parkingfloor int not null,
registrationNo int primary key,
datebefore  timestamp null default null,
dateafter timestamp null default null,
constraint fk_refer foreign key (registrationNo) 
references Vehicle(registration_No)                                        
);

create table Payment(
registrationNo int Primary key,
payment int default null,
constraint fk_refers1 foreign key (registrationNo) 
references Vehicle(registration_No) 
);
desc Vehicle;
desc ParkingSlot;
desc ParkingRecord;
desc Payment;

drop table ParkingRecord;
drop table ParkingSlot;
drop table Payment;
drop table Vehicle;

select * from ParkingSlot;
select * from ParkingRecord;
select * from Payment;
select * from Vehicle;
truncate table Vehicle;

delete from ParkingRecord where registrationNo=45678234;
delete from ParkingSlot where registrationNo=1567894;
delete from Vehicle where registration_No=1567894;
show tables;
select * from Vehicle where registration_No=12345678;

SELECT parkingfloor FROM parkingslot WHERE registrationNo=10;
insert into payment(registrationNo) values (12);

ALTER TABLE ParkingRecord
DROP FOREIGN KEY fk_refers;

