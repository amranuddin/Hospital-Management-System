-- Active: 1777530565774@@127.0.0.1@3306@hospital_management
CREATE DATABASE IF NOT EXISTS hospital_management;

USE hospital_management;

CREATE TABLE IF NOT EXISTS app_user (
    user_id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) NOT NULL UNIQUE,
    password_salt VARCHAR(64) NOT NULL,
    password_hash VARCHAR(128) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS patient (
    patient_id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    age INT,
    gender VARCHAR(20),
    phone VARCHAR(20),
    address VARCHAR(255),
    blood_group VARCHAR(10),
    symptoms VARCHAR(500)
);

CREATE TABLE IF NOT EXISTS doctor (
    doctor_id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    specialization VARCHAR(100),
    available_time VARCHAR(100),
    phone VARCHAR(20),
    email VARCHAR(100),
    chamber_no VARCHAR(20),
    consultation_fee DECIMAL(10,2)
);

CREATE TABLE IF NOT EXISTS appointment (
    appointment_id INT PRIMARY KEY AUTO_INCREMENT,
    patient_id INT NOT NULL,
    doctor_id INT NOT NULL,
    appointment_date DATE,
    appointment_time TIME,
    reason VARCHAR(255),
    status VARCHAR(30) DEFAULT 'Scheduled',
    FOREIGN KEY (patient_id)  REFERENCES patient(patient_id),
    FOREIGN KEY (doctor_id)    REFERENCES doctor(doctor_id)
);
CREATE TABLE IF NOT EXISTS bed (
    bed_id INT PRIMARY KEY AUTO_INCREMENT,
    bed_number VARCHAR(20),
    room_number VARCHAR(20),
    main_category VARCHAR(30),
    sub_category VARCHAR(60),
    status VARCHAR(30) DEFAULT 'Available',
    patient_identifier VARCHAR(120) DEFAULT 'None',
    admission_date VARCHAR(30) DEFAULT 'N/A',
    assigned_staff VARCHAR(120) DEFAULT 'None',
    has_ventilator BOOLEAN DEFAULT FALSE,
    has_monitor BOOLEAN DEFAULT FALSE,
    has_oxygen BOOLEAN DEFAULT FALSE
);


CREATE TABLE IF NOT EXISTS staff_member (
    staff_id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100),
    position VARCHAR(100),
    shift VARCHAR(50),
    status VARCHAR(30) DEFAULT 'On-Duty',
    phone VARCHAR(20),
    email VARCHAR(100)
);

CREATE TABLE IF NOT EXISTS bill (
    bill_id INT PRIMARY KEY AUTO_INCREMENT,
    patient_id INT NOT NULL,
    consultation_charge DECIMAL(10,2) DEFAULT 0,
    room_charge DECIMAL(10,2) DEFAULT 0,
    medicine_charge DECIMAL(10,2) DEFAULT 0,
    test_charge DECIMAL(10,2) DEFAULT 0,
    total_amount DECIMAL(10,2) DEFAULT 0,
    payment_status VARCHAR(30) DEFAULT 'Unpaid',
    payment_date DATE,
    FOREIGN KEY (patient_id) 
    REFERENCES patient(patient_id)
);

SELECT * FROM patient;

UPDATE patient SET name ='amran uddin' WHERE patient_id =1;

INSERT INTO Patient ( name, age, gender, phone, address,blood_group,symptoms)
VALUES ( 'Rahim', 25, 'Male', '01712345678', 'Dhaka', 'A+', 'Fever and cough');

DELETE FROM Patient
WHERE name = 'Rahim';
