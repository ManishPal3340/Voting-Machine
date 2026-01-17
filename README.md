# Voting-Machine
Console-based Voting Machine System built using Java, JDBC, and MySQL. The project allows voter registration, secure vote casting, prevents duplicate voting, and displays election results.


# 🗳️ Voting Machine System (Console Based)

A console-based Voting Machine application developed using **Java**, **JDBC**, and **MySQL**.
This project simulates a real-world voting system where voters can register, cast votes securely,
and view election results while preventing duplicate voting.

---

## 📌 Project Objective

The main objective of this project is to:
- Create a simple and secure voting system
- Prevent multiple voting by the same voter
- Store and manage voting data using MySQL
- Practice Java JDBC database connectivity

---

## 🚀 Features

- Voter Registration (Age verification)
- Candidate List Display
- Secure Vote Casting
- Duplicate Vote Prevention
- Real-Time Vote Counting
- Result Declaration
- Console-Based User Interface

---

## 🛠️ Technologies Used

- Java (Core Java)
- JDBC (Java Database Connectivity)
- MySQL Database
- Console Application

---

🗂️ Database Design (MySQL)
📌 Database Name
CREATE DATABASE voting_db;
USE voting_db;

📌 Voter Table
CREATE TABLE voters (
    voter_id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100),
    age INT,
    has_voted BOOLEAN DEFAULT FALSE
);

📌 Candidate Table
CREATE TABLE candidates (
    candidate_id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100),
    party VARCHAR(100),
    votes INT DEFAULT 0
);

📌 Insert Sample Candidates
INSERT INTO candidates (name, party) VALUES
('Rahul Sharma', 'Party A'),
('Amit Kumar', 'Party B'),
('Neha Singh', 'Party C');

