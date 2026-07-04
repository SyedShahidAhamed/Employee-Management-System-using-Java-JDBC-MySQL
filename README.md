
# 🚀 Employee Management System (JDBC)

![Java](https://img.shields.io/badge/Java-21-orange)
![JDBC](https://img.shields.io/badge/JDBC-API-blue)
![MySQL](https://img.shields.io/badge/MySQL-8.0-blue)
![License](https://img.shields.io/badge/License-MIT-green)
![Status](https://img.shields.io/badge/Project-Completed-success)

A **Java Console-Based Employee Management System** built using **Core Java, JDBC, and MySQL** following a **Layered Architecture (Model → DAO → Service → Menu)**.

The application provides secure login authentication and complete CRUD (Create, Read, Update, Delete) operations for employee management.

---

# 📌 Features

- 🔐 Login Authentication (3 Login Attempts)
- ➕ Add Employee
- 📋 View All Employees
- 🔍 Search Employee by ID
- ✏️ Update Employee Details
- 🗑️ Delete Employee
- ✅ Duplicate Employee ID Validation
- ✅ Input Validation
- ⚠️ Exception Handling
- 🏗️ Layered Architecture
- 💾 MySQL Database Integration using JDBC

---

# 🛠️ Technologies Used

| Technology | Version |
|------------|----------|
| Java | JDK 21 |
| JDBC | JDBC API |
| MySQL | 8.x |
| VS Code | Latest |
| Git | Version Control |

---

# 📂 Project Structure

```text
Employee_Management_System
│
├── src
│   ├── dao
│   ├── model
│   ├── service
│   ├── util
│   ├── loginaccess
│   ├── menu
│   └── Main.java
│
├── database
│   └── employee_db.sql
│
├── lib
│   └── mysql-connector-j-9.7.0.jar
│
├── screenshots
│   ├── login.png
│   ├── login-failed.png
│   ├── menu.png
│   ├── add-employee.png
│   ├── view-employees.png
│   ├── search-employee.png
│   ├── update-employee.png
│   ├── updated-employee.png
│   └── delete-employee.png
│
├── README.md
└── .gitignore
```

---

# 🗄️ Database Schema

### Employees Table

| Column | Type |
|---------|------|
| ID | INT (Primary Key) |
| NAME | VARCHAR(100) |
| AGE | INT |
| DEPT | VARCHAR(100) |
| SALARY | DOUBLE |

---

# 📸 Screenshots

## 🔐 Login Screen

Secure login before accessing the system.

![Login](screenshots/login.png)

---

## ❌ Invalid Login

Three login attempts are allowed.

![Invalid Login](screenshots/login-failed.png)

---

## 🏠 Main Menu

Main navigation menu of the application.

![Menu](screenshots/menu.png)

---

## ➕ Add Employee

Insert a new employee into the database.

![Add Employee](screenshots/add-employee.png)

---

## 📋 View Employees

Display all employee records.

![View Employees](screenshots/view-employees.png)

---

## 🔍 Search Employee

Search an employee using Employee ID.

![Search Employee](screenshots/search-employee.png)

---

## ✏️ Update Employee

Modify employee information.

![Update Employee](screenshots/update-employee.png)

---

## ✅ Updated Employee

Employee information after successful update.

![Updated Employee](screenshots/updated-employee.png)

---

## 🗑️ Delete Employee

Delete an employee using Employee ID.

![Delete Employee](screenshots/delete-employee.png)

---

# ⚙️ How to Run

## 1️⃣ Clone Repository

```bash
git clone <repository-url>
```

## 2️⃣ Open in VS Code

Open the project folder.

## 3️⃣ Import Database

Execute

```
database/employee_db.sql
```

using MySQL Workbench or MySQL Command Line.

## 4️⃣ Add MySQL Connector

Place

```
mysql-connector-j-9.7.0.jar
```

inside

```
lib/
```

## 5️⃣ Compile

```bash
javac -cp "lib/mysql-connector-j-9.7.0.jar" -d bin src/**/*.java
```

## 6️⃣ Run

```bash
java -cp "bin;lib/mysql-connector-j-9.7.0.jar" Main
```

---

# 💡 Concepts Demonstrated

- Core Java
- OOP Principles
- Packages
- Exception Handling
- JDBC
- MySQL
- PreparedStatement
- CRUD Operations
- DAO Design Pattern
- Service Layer
- Layered Architecture
- Input Validation

---

# 🚀 Future Enhancements

- Search Employee by Name
- Department-wise Employee Listing
- Salary Sorting
- Employee Count Dashboard
- Spring Boot REST API Version
- Spring Security Authentication
- React Frontend Integration

---

# 👨‍💻 Author

**Syed Shahid Ahamed**

Java Backend Developer | Java Full Stack Learner

---

# ⭐ If you found this project useful, consider giving it a Star.