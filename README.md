# clinic-token-system
Clinic appointment booking with token numbers, so patients know their turn. Built with Java, Servlets, JSP, JDBC and MariaDB.
# Clinic Token System

Patients often wait for hours at clinics without knowing when their turn will come. This web application lets them book a time slot and get a token number in advance.

## Features

- Patient registration and login, with BCrypt password hashing
- Session-based dashboard and logout
- Doctor list
- Slot booking with automatic token numbers
- Double booking prevented by a database unique constraint

## Planned

- My Appointments page
- Receptionist and doctor queue screens
- Appointment cancellation
- Spring Boot version

## Tech Stack

Java 21 (target), Servlets, JSP, JSTL, JDBC, MariaDB (XAMPP), Maven, Tomcat 11

## Setup

1. Install JDK 21 or newer, Maven, Tomcat 11 and XAMPP.
2. Start Apache and MySQL in XAMPP and open phpMyAdmin.
3. Run this script:

```sql
CREATE DATABASE clinic;
USE clinic;

CREATE TABLE users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE,
    phone VARCHAR(10) NOT NULL,
    password_hash VARCHAR(100) NOT NULL,
    role VARCHAR(20) NOT NULL DEFAULT 'PATIENT'
);

CREATE TABLE doctors (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    specialization VARCHAR(100) NOT NULL,
    start_time TIME NOT NULL,
    end_time TIME NOT NULL,
    slot_minutes INT NOT NULL
);

CREATE TABLE appointments (
    id INT AUTO_INCREMENT PRIMARY KEY,
    doctor_id INT NOT NULL,
    patient_id INT NOT NULL,
    appt_date DATE NOT NULL,
    slot_time TIME NOT NULL,
    token_no INT NOT NULL,
    status VARCHAR(20) NOT NULL DEFAULT 'BOOKED',
    UNIQUE (doctor_id, appt_date, slot_time),
    FOREIGN KEY (doctor_id) REFERENCES doctors(id),
    FOREIGN KEY (patient_id) REFERENCES users(id)
);

INSERT INTO doctors (name, specialization, start_time, end_time, slot_minutes)
VALUES ('Dr. Test One', 'General Physician', '10:00', '13:00', 15),
       ('Dr. Test Two', 'Dentist', '17:00', '20:00', 30);
```

4. The code connects to `localhost:3306` as `root` with an empty password. This is for local development only.
5. Build the project:

```
mvn clean package
```

6. Copy `target/clinic-token-system.war` into Tomcat's `webapps` folder and start Tomcat.
7. Open http://localhost:8080/clinic-token-system/register.html
