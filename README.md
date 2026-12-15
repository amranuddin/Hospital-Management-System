# 🏥 Hospital Management Mini System
### OOP & DBMS Academic Project

<p align="center">
  <a href="https://hms-kitten-5b6d93.netlify.app/">
    🌐 <strong>Visit Live Demo Website</strong>
  </a>
</p>

An interactive **Hospital Management Mini System** developed as an academic project using **Java, Object-Oriented Programming (OOP), and Database Management System (DBMS)** concepts.

The project aims to simplify essential hospital administrative activities, including patient registration, doctor management, appointment scheduling, and database record management.

It demonstrates fundamental OOP principles, MVC architectural design, relational database concepts, and SQL operations through a desktop-based application.

---

## 👥 Our Development Team

<table align="center">
  <tr>
    <td align="center" width="220">
      <img src="./images/member1.jpeg" width="150" height="170" alt="Amran Uddin">
      <br><br>
      <strong>Amran Uddin</strong>
    </td>
    <td align="center" width="220">
      <img src="./images/member2.jpeg" width="150" height="170" alt="Fahad Ferdous Jahid">
      <br><br>
      <strong>Fahad Ferdous Jahid</strong>
    </td>
    <td align="center" width="220">
      <br><br><br>
      <strong>Jannatul Mariya</strong>
      <br>
      <sub>Team Member</sub>
    </td>
  </tr>
</table>

---

## 👨‍🏫 Project Supervision

<table align="center">
  <tr>
    <td align="center" width="250">
      <strong>Golam Mostofa Naeem</strong>
      <br>
      <sub>Lecturer</sub>
      <br>
      <sub>OOP Project Supervision</sub>
    </td>
    <td align="center" width="250">
      <strong>Shrabanti Chowdhury</strong>
      <br>
      <sub>Lecturer</sub>
      <br>
      <sub>DBMS Project Supervision</sub>
    </td>
  </tr>
</table>

---

## 🛠️ OOP Implementation

This project demonstrates the four fundamental pillars of Object-Oriented Programming.

### 1. Encapsulation
- Patient and Doctor attributes are declared as `private`.
- Getter and setter methods provide controlled access to object attributes.
- Helps protect object data from direct external modification.

### 2. Inheritance
- The main UI class extends Java Swing's `JFrame` class.
- Example: `public class Project extends JFrame`
- Inherits window management and GUI functionalities from `JFrame`.

### 3. Polymorphism
- Method overriding is implemented through the `toString()` method in the `Patient` and `Doctor` model classes.
- Provides meaningful object representations in components such as `JComboBox`.

### 4. Abstraction
- Separates user interface operations from internal business logic.
- Allows the View to interact with system-level methods without handling all underlying processing details.

---

## 🎯 Core Feature Modules

### 1. Patient Registration
- Collects patient information, including name, age, gender, phone, address, blood group, and symptoms.
- Uses exception handling, including `NumberFormatException`, for numeric input validation.
- Stores patient information in the database.
- Updates patient records and appointment selection components after registration.

### 2. Doctor Management
- Maintains doctor information and professional details.
- Includes medical specializations such as Cardiologist, Pediatrician, and Neurologist.
- Stores information such as doctor name, specialization, available time, phone, email, chamber number, and consultation fee.

### 3. Doctor Appointment Scheduler
- Retrieves registered patient records for appointment selection.
- Connects patient and doctor information through appointment records.
- Supports appointment scheduling.
- Generates an appointment confirmation slip through a modal dialog.

### 4. Database Management
- Stores and retrieves hospital-related records.
- Maintains structured patient, doctor, appointment, bed, staff, and billing information.
- Uses relational database constraints to maintain data consistency.

---

## 🏗️ Architectural Pattern (MVC)

The application follows the **Model-View-Controller (MVC)** architectural pattern and the Separation of Concerns principle.

| MVC Component | Implementation | Responsibility |
|---|---|---|
| Model | `Patient`, `Doctor` | Represents application data and attributes |
| Controller / Core Engine | `HospitalSystem` | Handles business logic and application operations |
| View | `Project` / Swing UI | Displays the graphical user interface |
| Database Layer | MySQL operations | Stores and retrieves application records |

This structure helps separate data management, business logic, and user interface responsibilities.

---

## 🗄️ Database Integration (DBMS)

The project uses **MySQL** as its Relational Database Management System (RDBMS) for storing and managing hospital information.

### Database Information

| Property | Specification |
|---|---|
| Database Name | `hospital_management` |
| DBMS | MySQL |
| Database Type | Relational Database |
| Query Language | SQL |

### Database Schema

The database consists of seven tables:

| Table Name | Description |
|---|---|
| `app_user` | Stores user account and authentication-related information |
| `patient` | Stores patient personal and medical information |
| `doctor` | Stores doctor profiles and professional information |
| `appointment` | Stores patient-doctor appointment records |
| `bed` | Stores bed, room, and facility information |
| `staff_member` | Stores hospital staff information |
| `bill` | Stores patient billing and payment information |

### SQL Concepts Implemented

#### 1. Data Definition Language (DDL)
Used to define and manage database structures.

- `CREATE DATABASE`
- `CREATE TABLE`
- `USE`

#### 2. Data Manipulation Language (DML)
Used to insert, modify, and delete records.

- `INSERT`
- `UPDATE`
- `DELETE`

#### 3. Data Query Language (DQL)
Used to retrieve information from database tables.

- `SELECT`
- `SELECT *`

#### 4. Database Constraints

The following constraints are used in the database schema:

- **PRIMARY KEY:** Uniquely identifies each record.
- **FOREIGN KEY:** Establishes relationships between tables.
- **UNIQUE:** Prevents duplicate usernames in the `app_user` table.
- **NOT NULL:** Ensures required fields contain values.
- **DEFAULT:** Assigns predefined values when no explicit value is provided.

#### 5. Keys and Relationships

The database uses `AUTO_INCREMENT` primary keys for automatic record identification.

Implemented foreign key relationships:

| Parent Table | Child Table | Relationship |
|---|---|---|
| `patient` | `appointment` | One-to-Many |
| `doctor` | `appointment` | One-to-Many |
| `patient` | `bill` | One-to-Many |

These relationships help maintain referential integrity between related records.

#### 6. SQL Data Types

The database uses different SQL data types according to the requirements of each field:

- `INT`
- `VARCHAR`
- `DECIMAL`
- `DATE`
- `TIME`
- `BOOLEAN`
- `TIMESTAMP`

---

## ⚙️ Technical Specifications

| Category | Technology / Concept |
|---|---|
| Programming Language | Java |
| GUI Framework | Java Swing |
| OOP Concepts | Encapsulation, Inheritance, Polymorphism, Abstraction |
| Architecture | Model-View-Controller (MVC) |
| Design Principle | Separation of Concerns |
| Data Structures | ArrayList |
| Database Management System | MySQL |
| Database Architecture | Relational Database (RDBMS) |
| Query Language | SQL |
| SQL Operations | DDL, DML, DQL |
| Database Constraints | Primary Key, Foreign Key, UNIQUE, NOT NULL, DEFAULT |
| Database Features | AUTO_INCREMENT, Referential Integrity |
| SQL Data Types | INT, VARCHAR, DECIMAL, DATE, TIME, BOOLEAN, TIMESTAMP |
| Exception Handling | Java Exception Handling |
| Demo Website | Netlify |

---

## 🎓 Project Objectives

- Apply fundamental OOP principles in a practical application.
- Understand MVC architecture and separation of concerns.
- Develop a desktop-based hospital management application.
- Implement database connectivity and persistent data storage.
- Practice SQL commands and relational database management.
- Understand primary keys, foreign keys, and database constraints.
- Gain practical experience in Java Swing and MySQL integration.

---

## 🚀 Future Improvements

- Implement advanced search and filtering options.
- Add more comprehensive appointment management.
- Improve billing and payment management.
- Introduce database normalization and indexing where appropriate.
- Add reporting and hospital statistics.
- Improve authentication and access control.

---

<p align="center">
  <strong>Hospital Management Mini System</strong>
  <br>
  <sub>An Academic Project Demonstrating OOP and DBMS Concepts</sub>
</p>
