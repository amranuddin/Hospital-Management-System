-- Active: 1777530565774@@127.0.0.1@3306@hospital_management
CREATE DATABASE IF NOT EXISTS hospital_management;

USE hospital_management;

-- User Authentication (Sign Up & Log In)
CREATE TABLE IF NOT EXISTS users (
    user_id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(100) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL,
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
    status VARCHAR(30) DEFAULT 'Waiting',
    FOREIGN KEY (patient_id) REFERENCES patient(patient_id) ON DELETE CASCADE,
    FOREIGN KEY (doctor_id) REFERENCES doctor(doctor_id) ON DELETE CASCADE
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
    tax_percent DECIMAL(5,2) DEFAULT 5.00,
    discount_amount DECIMAL(10,2) DEFAULT 0,
    advance_deposit DECIMAL(10,2) DEFAULT 0,
    total_amount DECIMAL(10,2) DEFAULT 0,
    payment_method VARCHAR(50) DEFAULT 'Cash',
    payment_status VARCHAR(30) DEFAULT 'Unpaid',
    payment_date DATE,
    FOREIGN KEY (patient_id) REFERENCES patient(patient_id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS emergency_request (
    request_id INT PRIMARY KEY AUTO_INCREMENT,
    patient_name VARCHAR(100) NOT NULL,
    required_type VARCHAR(60) NOT NULL,
    priority_level VARCHAR(30) NOT NULL,
    status VARCHAR(30) DEFAULT 'Pending'
);

CREATE TABLE IF NOT EXISTS notice_board (
    notice_id INT PRIMARY KEY AUTO_INCREMENT,
    notice_text TEXT NOT NULL,
    posted_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);



INSERT INTO bed (bed_number, room_number, main_category, sub_category, has_ventilator, has_monitor, has_oxygen) VALUES
('C-101', '101', 'Cabin', 'VIP Single', TRUE, TRUE, TRUE),
('C-102', '102', 'Cabin', 'Deluxe AC', FALSE, TRUE, TRUE),
('C-103', '103', 'Cabin', 'Double AC', FALSE, TRUE, TRUE),
('C-104', '104', 'Cabin', 'Non-AC Cabin', FALSE, FALSE, TRUE),
('W-201', '201', 'Ward', 'Male Ward', FALSE, TRUE, TRUE),
('W-202', '202', 'Ward', 'Female Ward', FALSE, TRUE, TRUE),
('W-203', '203', 'Ward', 'Pediatric (Child) Ward', FALSE, TRUE, TRUE),
('W-204', '204', 'Ward', 'Isolation Ward', TRUE, TRUE, TRUE);

SELECT * FROM patient;
