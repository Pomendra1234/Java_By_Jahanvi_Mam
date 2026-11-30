create database SmartParkingLotDatabase;
use SmartParkingLotDatabase;
create table Vehicle(
registration_No int primary key not null,
vehicleType varchar(5)  check (vehicleType='Bike' or vehicleType='Car' or vehicleType='SUV') NOT NULL
);

create table ParkingSlot(
parkingfloor int,
parkinglotno int,
registrationNo int default null,
Primary key(parkinglotno,parkingfloor)
);

create table ParkingRecord(
parkinglotno int not null,
parkingfloor int not null,
registrationNo int primary key,
datebefore  timestamp null default null,
dateafter timestamp null default null,
constraint fk_refer foreign key (registrationNo) 
references Vehicle(registration_No),
constraint fk_refers foreign key (parkinglotno,parkingfloor) 
references ParkingSlot(parkinglotno,parkingfloor),
Unique(parkinglotno,parkingfloor)                                          
);

create table Payment(
registrationNo int Primary key,
payment int not null,
constraint fk_refers1 foreign key (registrationNo) 
references Vehicle(registration_No) 
);
desc Vehicle;
desc ParkingSlot;
desc ParkingRecord;
desc Payment;
drop table ParkingSlot;
drop table ParkingRecord;
select * from ParkingSlot;
select * from ParkingRecord;
select * from Payment;
select * from Vehicle;


