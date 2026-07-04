-- ============================================
-- Employee Management System Database Script
-- Author : Syed Shahid Ahamed
-- ============================================

-- Create Database
CREATE DATABASE IF NOT EXISTS employee_db;

-- Use Database
USE employee_db;

-- Create Employees Table
CREATE TABLE IF NOT EXISTS employees (

    id INT PRIMARY KEY,

    name VARCHAR(100) NOT NULL,

    age INT NOT NULL CHECK(age >= 18),

    dept VARCHAR(100) NOT NULL,

    salary DOUBLE NOT NULL CHECK(salary >= 0)

);

-- Sample Data
INSERT INTO employees (id, name, age, dept, salary) VALUES
(1, 'Shahid', 22, 'Development', 80000),
(2, 'Rahul', 24, 'Testing', 65000),
(3, 'Kiran', 27, 'HR', 55000),
(4, 'Priya', 25, 'Finance', 70000),
(5, 'Arjun', 30, 'Development', 90000);

-- Verify Data
SELECT * FROM employees;