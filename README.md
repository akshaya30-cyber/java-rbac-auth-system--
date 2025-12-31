Java RBAC Authentication System

A Role-Based Access Control (RBAC) authentication system built using Java, MySQL, and JDBC.  
This project demonstrates secure login with hashed passwords and role-based access.

Features
- User login with username and password
- Password hashing using SHA-256
- Role-based access (ADMIN / USER)
- MySQL database integration using JDBC
- Console-based application

Technologies Used
- Java
- MySQL
- JDBC (MySQL Connector/J)
- IntelliJ IDEA

Database
Database Name: rbac_db

Table:
users (username, password, role)

Passwords are stored in hashed format.

How It Works
1. User enters username and password
2. Password is hashed in Java
3. Hashed password is compared with database value
4. Access is granted based on role

Project Structure
src/
- Main.java
- PasswordUtil.java

## Author
Akshaya Arunachalam
