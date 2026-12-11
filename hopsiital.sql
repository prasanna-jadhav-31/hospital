CREATE DATABASE hospital_db;
USE hospital_db;

CREATE TABLE doctor (
    doctor_id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100),
    specialization VARCHAR(100),
    fee DOUBLE
);

CREATE TABLE patient (
    patient_id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100),
    age INT,
    diagnosis VARCHAR(200)

);





CREATE TABLE appointment (
    appointment_id INT PRIMARY KEY AUTO_INCREMENT,
    patient_id INT,
    doctor_id INT,
    appt_date VARCHAR(20),
    status VARCHAR(20) DEFAULT 'Scheduled',
    FOREIGN KEY (patient_id) REFERENCES patient(patient_id),
    FOREIGN KEY (doctor_id) REFERENCES doctor(doctor_id)
);

CREATE TABLE emergency_ward (
    ward_id INT PRIMARY KEY AUTO_INCREMENT,
    patient_id INT,
    bed_no VARCHAR(20),
    severity VARCHAR(20),
    status VARCHAR(20) DEFAULT 'Admitted',
    FOREIGN KEY (patient_id) REFERENCES patient(patient_id)
);

CREATE TABLE billing (
    bill_id INT PRIMARY KEY AUTO_INCREMENT,
    patient_id INT,
    amount DOUBLE,
    status VARCHAR(20) DEFAULT 'Unpaid',
    FOREIGN KEY (patient_id) REFERENCES patient(patient_id)
);
