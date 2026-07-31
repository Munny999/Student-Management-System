# Student Management System

A console-based Student Management System developed using Java, JDBC, and MySQL.

## Features

- Add a new student
- View all students
- Search student by ID
- Update student details
- Delete student records
- Menu-driven console interface

## Technologies Used

- Java
- JDBC
- MySQL
- SQL
- VS Code
- MySQL Workbench

## Database

The application uses a MySQL database named `studentdb`.

The `students` table contains:

- ID
- Name
- Email
- Marks

## Database Setup

```sql
CREATE DATABASE studentdb;

USE studentdb;

CREATE TABLE students (
    id INT PRIMARY KEY,
    name VARCHAR(100),
    email VARCHAR(100),
    marks DOUBLE
);