# 📘 Student Attendance Management System (SAMS)

A JavaFX-based desktop application for managing student attendance, course registration, and lecture schedules with layered architecture and Hibernate ORM.

---

## 🚀 Features

### 👤 Admin Role:
- Add new students
- Add courses
- Register students to courses
- Set lecture schedules for students

### 👨‍🏫 Lecture Role:
- View scheduled lectures
- Track student attendance

---

## 🧰 Technologies Used

- Java 17+
- JavaFX 22
- Hibernate ORM
- MySQL
- Layered Architecture
- Maven (for dependencies)

---

## 📦 Project Structure
sams/
├── src/
│ ├── lk.sams.Controllers/ # JavaFX controllers
│ ├── lk.sams.Entities/ # Hibernate entities
│ ├── lk.sams.BO/ # Business logic
│ ├── lk.sams.DAO/ # Data access layer
│ ├── lk.sams.Util/ # Hibernate config
│ └── lk.sams/Launcher.java # Application entry point
├── resources/
│ ├── fxml/ # FXML layout files
│ └── application.properties # DB configs
└── README.md



---

## 🛠️ Setup Instructions

### 1. 🔧 Prerequisites

- Java JDK 17 or above
- MySQL installed and running
- Maven installed (optional if not using precompiled JAR)

---

### 2. 🗃️ Create the Database

1. Open **MySQL Terminal** and create a database named:

```sql
CREATE DATABASE sams;
USE sams;

INSERT INTO User (
    user_id,
    username,
    Address,
    user_phone,
    user_email,
    Position,
    password
) VALUES (
    'U001',
    'admin',
    '123 Admin Street, Colombo',
    '0771234567',
    'admin@example.com',
    'Admin',
    'admin123'
);


