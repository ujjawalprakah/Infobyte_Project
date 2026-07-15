# Java Console Applications Portfolio

Welcome to the **Java Console Applications Portfolio**. This repository contains a collection of five modular, console-based Java applications ranging from simple utility games to database-integrated systems. These programs demonstrate core Java concepts, object-oriented programming (OOP), state management, collection frameworks, and database connectivity (JDBC).

---

## 📂 Repository Contents

| # | Application Name | Core Concepts Demonstrated | External Dependencies |
|---|------------------|---------------------------|-----------------------|
| 1 | **Digital Library System** | OOP, Collections (`List`, `ArrayList`), State Management | None |
| 2 | **ATM Interface** | Encapsulation, Class Collaboration, Simulation | None |
| 3 | **Number Guessing Game** | Control Flow, Randomization, Scoring Logic | None |
| 4 | **Online Exam System** | Multi-class Architecture, Simple Authentication, Session Timers | None |
| 5 | **Online Reservation System** | Database Connectivity (JDBC), CRUD Operations, Prepared Statements | MySQL Connector/J |

---

## 🛠️ Application Deep Dives

### 1. Digital Library System (`Digitallibrary.java`)
A fully-featured CLI Digital Library that segregates administrative and regular user capabilities.
* **Key Features:**
  * **Admin Role:** Create, Read, Update, and Delete (CRUD) books in the inventory.
  * **User Role:** Browse catalog, search for books by title (case-insensitive substring match), issue books (which moves them from "Available" to "Issued"), and return books.
* **Design Pattern:** Separates concerns between the controller (`Digitallibrary`) and the domain model (`Book`).

---

### 2. ATM Interface (`AtmInterface.java`)
A secure command-line ATM simulation replicating financial transaction workflows.
* **Key Features:**
  * Secure authentication checkpoint at startup.
  * State tracking for account balances.
  * Support for **Withdrawals** (with validation checking), **Deposits**, and **Transfers**.
  * Complete auditing with a transaction history ledger.
* **Architecture:** Utilizes a highly modular structure involving nested classes for `User`, `Account`, `Transaction`, and `ATMOperations`.

---

### 3. Number Guessing Game (`NumberGuessingGame.java`)
An engaging, multi-round mathematical guessing game built to test logical deduction.
* **Key Features:**
  * Random number generation within a bound range ($1 - 100$).
  * Dynamic feedback (e.g., "Too Low!", "Too High!") to guide the player.
  * High-score algorithm rewarding fewer attempts:
    $$	ext{Score} = (	ext{Max Attempts} - 	ext{Attempts Used} + 1) 	imes 10$$
  * Persistent scoring across multiple rounds.

---

### 4. Online Exam System (`OnlineExamSystem.java`)
A timed academic examination portal designed to mimic real-world testing interfaces.
* **Key Features:**
  * Security system supporting profile and password updates.
  * Exam session initialization equipped with an automated execution timer ($60$-second deadline).
  * Auto-submission safeguard when the session timer expires.
  * Immediate scoring report upon submission.

---

### 5. Online Database Reservation System (`ReservationSystemDB.java`)
An enterprise-style JDBC application executing transactional queries against a relational database.
* **Key Features:**
  * Relational database integration using **MySQL**.
  * Prepared statements preventing SQL injection attacks.
  * Automated unique 6-digit PNR generation algorithm.
  * CRUD actions covering ticket reservations and cancellation verification.

---

## 🚀 Getting Started

### Prerequisites
* **Java Development Kit (JDK):** Version 8 or higher.
* **MySQL Database Server** (Required only for the Reservation System).
* **MySQL Connector/J (JDBC Driver):** Required only for the Reservation System.

---

## ⚙️ Compilation & Execution

To compile and run any of these applications, navigate to the directory containing the source files and execute the following commands in your terminal:

### 1. Digital Library System
```bash
javac Digitallibrary.java
java Digitallibrary
```

### 2. ATM Interface
```bash
javac AtmInterface.java
java AtmInterface
```

### 3. Number Guessing Game
```bash
javac NumberGuessingGame.java
java NumberGuessingGame
```

### 4. Online Exam System
```bash
javac OnlineExamSystem.java
java OnlineExamSystem
```

### 5. Online Reservation System
#### Database Setup
Before running the database reservation program, you must set up your MySQL instance:
1. Log in to your MySQL terminal:
   ```sql
   CREATE DATABASE reservation_db;
   USE reservation_db;

   -- Create Users table for login
   CREATE TABLE users (
       username VARCHAR(50) PRIMARY KEY,
       password VARCHAR(50) NOT NULL
   );

   -- Insert mock user
   INSERT INTO users (username, password) VALUES ('admin', 'password');

   -- Create Reservations table
   CREATE TABLE reservations (
       pnr INT PRIMARY KEY,
       name VARCHAR(100) NOT NULL,
       train_no INT NOT NULL,
       class_type VARCHAR(50) NOT NULL,
       journey_date DATE NOT NULL,
       from_station VARCHAR(100) NOT NULL,
       to_station VARCHAR(100) NOT NULL
   );
   ```

2. Compile and run with the MySQL Connector JAR added to your classpath:
   * **Linux/macOS:**
     ```bash
     javac ReservationSystemDB.java
     java -cp .:mysql-connector-java-8.x.jar ReservationSystemDB
     ```
   * **Windows:**
     ```cmd
     javac ReservationSystemDB.java
     java -cp .;mysql-connector-java-8.x.jar ReservationSystemDB
     ```

---

## 📝 Credentials for Fast Testing

Use these default credentials to log in and test the functional modules:

* **ATM Interface:** 
  * **User ID:** `admin`
  * **PIN:** `1234`
* **Online Exam System:** 
  * **Username:** `admin`
  * **Password:** `1234`
* **Online Reservation System:** 
  * **Username:** `admin` *(ensure you insert this into your `users` table as configured above)*
  * **Password:** `password`