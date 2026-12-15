# 🏥 Hospital Management Mini System

### OOP & DBMS Academic Project

\<p align="center">
&#x20; \<a href="[https://hms-kitten-5b6d93.netlify.app/](https://hms-kitten-5b6d93.netlify.app/)">
&#x20;   \<strong>🌐 Live Demo Website\</strong>
&#x20; \</a>
\</p>

## 📖 Project Overview

The **Hospital Management Mini System** is an academic project developed using Java, Object-Oriented Programming (OOP), MySQL, and SQL.

The project demonstrates how a hospital management system can organize patient information, doctor details, appointments, and other hospital-related records through a graphical user interface.

It combines OOP concepts with database management concepts to demonstrate practical software development and database operations.

## 👥 Our Development Team

\<table align="center">   \<tr>     \<td align="center" width="200">       \<img src="./images/member1.jpeg" width="150" height="170" alt="Amran Uddin">\<br>       \<b>Amran Uddin\</b>\<br>       \<sub>Team Leader\</sub>     \</td>     \<td align="center" width="200">       \<img src="./images/member2.jpeg" width="150" height="170" alt="Fahad Ferdous Jahid">\<br>       \<b>Fahad Ferdous Jahid\</b>\<br>       \<sub>Team Member\</sub>     \</td>     \<td align="center" width="200">       \<b>Jannatul Mariya\</b>\<br>       \<sub>Team Member\</sub>     \</td>   \</tr> \</table>

## 🎓 Project Supervision

This academic project was completed under the supervision of the following faculty members.

**Department of Computer Science and Engineering (CSE)**
**Metropolitan University, Bangladesh**

\<table align="center">   \<tr>     \<th align="center">Supervisor\</th>     \<th align="center">Designation\</th>     \<th align="center">Supervision Area\</th>   \</tr>   \<tr>     \<td align="center">\<b>Golam Mostofa Naeem\</b>\</td>     \<td align="center">Lecturer\</td>     \<td align="center">Object-Oriented Programming (OOP)\</td>   \</tr>   \<tr>     \<td align="center">\<b>Shrabanti Chowdhury\</b>\</td>     \<td align="center">Lecturer\</td>     \<td align="center">Database Management System (DBMS)\</td>   \</tr> \</table>

## ✨ Key Features

### 1. Patient Registration

- Register new patients with relevant information.
- Store patient details in the database.
- Retrieve and display patient records.
- Handle invalid numeric input using exception handling.

### 2. Doctor Management

- Maintain doctor information.
- Display doctor profiles and specializations.
- Organize doctor-related information.

### 3. Doctor Appointment Scheduler

- Select patients dynamically.
- Choose doctors based on their specializations.
- Display chamber and appointment information.
- Schedule appointments and show confirmation details.

### 4. Database Management

- Store and retrieve hospital-related records.
- Maintain persistent data using MySQL.
- Perform database operations using SQL.

## 🧩 Object-Oriented Programming (OOP) Concepts

The project demonstrates the four fundamental principles of OOP.

| OOP Concept   | Implementation                                                                               |
| ------------- | -------------------------------------------------------------------------------------------- |
| Encapsulation | Private attributes with getter and setter methods in classes such as `Patient` and `Doctor`. |
| Inheritance   | The `Project` class extends `JFrame`.                                                        |
| Polymorphism  | Method overriding, including `toString()` in relevant classes.                               |
| Abstraction   | Separating user interface operations from core application logic.                            |

## 🏗️ MVC Architecture

The project follows an MVC-inspired structure to organize application components.

| Component               | Implementation                         |
| ----------------------- | -------------------------------------- |
| Model                   | `Patient`, `Doctor`                    |
| Controller / Core Logic | `HospitalSystem`                       |
| View                    | `Project` and Java Swing UI components |
| Database Layer          | MySQL database and SQL operations      |

## 🗄️ Database Management System (DBMS)

**Database Name:** `hospital_management`
**DBMS:** MySQL
**Query Language:** SQL

The project uses SQL (Structured Query Language) to create and manage the database, define tables, insert records, update information, delete records, and retrieve data.

### Database Tables

The database schema contains seven tables:

| No. | Table Name     | Purpose                                                      |
| --- | -------------- | ------------------------------------------------------------ |
| 1   | `app_user`     | Stores application user credentials and account information. |
| 2   | `patient`      | Stores patient information.                                  |
| 3   | `doctor`       | Stores doctor details and specialization information.        |
| 4   | `appointment`  | Stores patient-doctor appointment records.                   |
| 5   | `bed`          | Stores bed and room-related information.                     |
| 6   | `staff_member` | Stores hospital staff information.                           |
| 7   | `bill`         | Stores patient billing information.                          |

### SQL Commands Used

**1. DDL (Data Definition Language)**

Used to define and modify database structures.

- `CREATE DATABASE`
- `CREATE TABLE`
- `USE`

**2. DML (Data Manipulation Language)**

Used to insert, update, and delete records.

- `INSERT`
- `UPDATE`
- `DELETE`

**3. DQL (Data Query Language)**

Used to retrieve information from database tables.

- `SELECT`

### SQL Concepts Implemented

- Primary Key (`PRIMARY KEY`)
- Foreign Key (`FOREIGN KEY`)
- Unique Constraint (`UNIQUE`)
- Not Null Constraint (`NOT NULL`)
- Default Constraint (`DEFAULT`)
- Auto Increment (`AUTO_INCREMENT`)
- Database and table creation
- Data insertion, updating, deletion, and retrieval
- Relationships between database tables

### Foreign Key Relationships

The database schema defines the following relationships:

- `appointment.patient_id` references `patient.patient_id`.
- `appointment.doctor_id` references `doctor.doctor_id`.
- `bill.patient_id` references `patient.patient_id`.

These relationships connect appointment and billing records with their corresponding patient and doctor records.

### SQL Data Types

The database uses several SQL data types, including:

`INT`, `VARCHAR`, `DECIMAL`, `DATE`, `TIME`, `BOOLEAN`, and `TIMESTAMP`.

## 🛠️ Technologies Used

| Technology   | Purpose                               |
| ------------ | ------------------------------------- |
| Java         | Application development               |
| Java Swing   | Graphical User Interface (GUI)        |
| MySQL        | Database Management System            |
| SQL          | Database creation and data operations |
| NetBeans IDE | Development environment               |
| Git & GitHub | Version control and project hosting   |

## 🎯 Project Objectives

- Apply Object-Oriented Programming concepts in a practical application.
- Understand database design and SQL operations.
- Connect application logic with persistent database storage.
- Develop a graphical user interface using Java Swing.
- Gain practical experience in collaborative academic software development.

## 🚀 Future Improvements

- Add advanced patient search and filtering.
- Improve user authentication and authorization.
- Expand appointment management functionality.
- Add comprehensive billing and payment management.
- Improve database reporting and data analysis.
- Enhance the user interface and overall system usability.

## 🌐 Live Demo

Visit the project website:

[Hospital Management System – Live Demo](https://hms-kitten-5b6d93.netlify.app/)

---

\<p align="center">
&#x20; \<b>Department of Computer Science and Engineering (CSE)\</b>\<br>
&#x20; Metropolitan University, Bangladesh
\</p>

\<p align="center">
&#x20; Developed as an academic project demonstrating Object-Oriented Programming and Database Management System concepts.
\</p>
