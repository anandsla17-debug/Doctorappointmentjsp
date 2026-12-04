use doctorappointment;
create table patienttable(
token int primary key auto_increment,
patientname varchar(100),
age tinyint,
phoneno bigint,
problem text,
doctorname varchar(100),
timing varchar(20)
);
