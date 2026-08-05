# 👨‍💼 Employee Management System

A Java-based **Employee Management System** developed using **Java 17, Hibernate ORM (JPA), Maven, and MySQL**. This project follows a **Layered Architecture** and demonstrates the implementation of CRUD operations using Hibernate with JPA annotations.

The application is built as a **console-based application** in **Eclipse IDE** and is designed to provide a clean understanding of Hibernate ORM, DAO Pattern, Service Layer, and Object-Relational Mapping (ORM).

---

# 📖 Project Overview

This project allows users to efficiently manage employee records stored in a MySQL database. It follows the standard enterprise application architecture by separating the project into Entity, DAO, Service, Utility, and Main layers.

The application performs:

- Add Employee
- View Employee by ID
- View All Employees
- Update Employee Details
- Delete Employee Details

Additionally, it demonstrates the relationship between **Department** and **Employee** using Hibernate annotations.

---

# 🏗️ Project Architecture

```
                    User
                      │
                      ▼
              Main (Console Application)
                      │
                      ▼
                Service Layer
          (Business Logic & Validation)
                      │
                      ▼
                  DAO Layer
          (Database CRUD Operations)
                      │
                      ▼
           Hibernate ORM (JPA)
                      │
                      ▼
                MySQL Database
```

---

# 📂 Project Structure

```
EmployeeManagementSystem
│
├── src
│   ├── main
│   │
│   ├── java
│   │
│   │   └── com.employeemanagement
│   │
│   │       ├── entity
│   │       │      ├── Employee.java
│   │       │      └── Department.java
│   │       │
│   │       ├── dao
│   │       │      ├── EmployeeDAO.java
│   │       │      └── EmployeeDAOImpl.java
│   │       │
│   │       ├── service
│   │       │      ├── EmployeeService.java
│   │       │      └── EmployeeServiceImpl.java
│   │       │
│   │       ├── util
│   │       │      └── HibernateUtil.java
│   │       │
│   │       └── main
│   │              └── Main.java
│   │
│   └── resources
│          └── hibernate.cfg.xml
│
├── pom.xml
└── README.md
```

---

# ✨ Features

- Employee Registration
- View Employee Details
- View All Employees
- Update Employee Information
- Delete Employee
- Department Management
- Hibernate ORM Integration
- JPA Entity Mapping
- Layered Architecture
- Console Based User Interface
- Automatic Table Creation using Hibernate

---

# 💻 Technologies Used

| Technology | Description |
|------------|-------------|
| Java 17 | Programming Language |
| Hibernate ORM | ORM Framework |
| Jakarta Persistence (JPA) | ORM Specification |
| Maven | Dependency Management |
| MySQL | Relational Database |
| Eclipse IDE | Development Environment |
| JDBC | Database Connectivity |

---

# 🗄️ Database

### Database Name

```
employee_db
```

---

## Employee Table

| Field | Type |
|--------|------|
| id | INT |
| name | VARCHAR |
| email | VARCHAR |
| salary | DOUBLE |
| department_id | INT |

---

## Department Table

| Field | Type |
|--------|------|
| dept_id | INT |
| dept_name | VARCHAR |
| location | VARCHAR |

---

# 🔗 Entity Relationship

```
Department
      │
      │ One
      │
      ▼
Employee
      ▲
      │
      │ Many
```

One Department can contain multiple Employees.

Each Employee belongs to one Department.

Hibernate Mapping:

- @OneToMany
- @ManyToOne
- @JoinColumn

---

# 🔄 Application Workflow

```
User

↓

Main.java

↓

EmployeeService

↓

EmployeeServiceImpl

↓

EmployeeDAO

↓

EmployeeDAOImpl

↓

Hibernate Session

↓

MySQL Database
```

---

# 📌 CRUD Operations

### ➕ Add Employee

Stores a new employee in the MySQL database.

### 🔍 View Employee

Displays employee details using Employee ID.

### 📋 View All Employees

Retrieves and displays all employee records.

### ✏️ Update Employee

Updates employee information.

### ❌ Delete Employee

Deletes an employee from the database.

---

# 🛠️ Hibernate Concepts Used

- SessionFactory
- Session
- Transaction
- persist()
- merge()
- remove()
- createQuery()
- get()

---

# 🏷️ JPA Annotations Used

- @Entity
- @Table
- @Id
- @GeneratedValue
- @Column
- @OneToMany
- @ManyToOne
- @JoinColumn

---

# ▶️ How to Run the Project

## Step 1

Clone the repository

```bash
git clone https://github.com/JashandeepSingh02/EmployeeManagementSystem.git
```

---

## Step 2

Open Eclipse IDE.

Import the project as an Existing Maven Project.

---

## Step 3

Create a MySQL database.

```sql
CREATE DATABASE employee_db;
```

---

## Step 4

Open

```
hibernate.cfg.xml
```

Configure your MySQL username and password.

Example:

```xml
hibernate.connection.url=jdbc:mysql://localhost:3306/employee_db

hibernate.connection.username=root

hibernate.connection.password=your_password_here
```

---

## Step 5

Right-click the project.

```
Maven

↓

Update Project
```

---

## Step 6

Run

```
Main.java
```

---

# 📸 Sample Console Menu

```
======================================
 Employee Management System
======================================

1. Add Employee

2. View Employee

3. View All Employees

4. Update Employee

5. Delete Employee

6. Exit

======================================
```

---

# 🎯 Learning Objectives

This project helped me understand:

- Hibernate ORM
- Java Persistence API (JPA)
- Layered Architecture
- DAO Design Pattern
- Service Layer Pattern
- Object Relational Mapping
- MySQL Integration
- Maven Dependency Management
- CRUD Operations
- Entity Relationships
- Transaction Management

---

# 🚀 Future Enhancements

- Login Authentication
- Search Employee by Name
- Pagination
- Employee Salary Report
- Department CRUD Operations
- Spring Boot Integration
- REST API Development
- Web-Based User Interface using React

---

# 👨‍💻 Developer

**Jashandeep Singh**

**B.Tech Computer Science & Engineering (Cyber Security)**

**Lovely Professional University**

### Connect with Me

**GitHub**

https://github.com/JashandeepSingh02

**LinkedIn**

https://www.linkedin.com/in/jashandeepsingh05/

---

# 📜 License

This project is developed for educational and learning purposes as part of my Java Full Stack and Hibernate ORM learning journey.

---

⭐ If you found this project helpful, feel free to star the repository and share your feedback.
