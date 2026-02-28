# Java Secure Login System

## About This Project
I built this project to practice Java Object-Oriented Programming (OOP) and basic cybersecurity concepts. It is a console-based application where users can register and log in securely. 

The main goal of this project is to learn how to store passwords safely. Instead of saving passwords as plain text, the system uses the SHA-256 algorithm to hash them before saving them to the database.

## Features
* **Register & Login:** Users can easily create an account and log in.
* **SHA-256 Hashing:** Passwords are encrypted before being saved to the database.
* **Brute-Force Protection:** The system locks out after 5 incorrect password attempts.
* **SQL Injection Prevention:** Uses Java's `PreparedStatement` to parameterize database queries, effectively preventing SQL injection attacks.
* **Local Database:** Uses a local SQLite `.db` file to save user data.

## Technologies Used
* Java
* SQLite (Local Database)
* Eclipse IDE

## How to Run
1. Clone the project to your computer: 
   ```bash
   git clone [https://github.com/mervehan/Java-Secure-Login-System.git](https://github.com/mervehan/Java-Secure-Login-System.git)
