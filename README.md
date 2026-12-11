# Employee CRUD Management System

A Java-based Employee CRUD Management System developed using **Java, JDBC, MySQL, and Maven**. This project allows users to manage employee records through basic database operations.

## Project Overview

The Employee CRUD Management System performs essential employee record management operations. It connects a Java application to a MySQL database using JDBC.

## Features

- **Add Employee:** Register new employees.
- **View Employees:** Display all registered employee records.
- **Update Employee:** Modify an employee's department and role.
- **Delete Employee:** Remove employee records from the database.

## Technologies Used

| Technology | Purpose |
|---|---|
| Java | Application development |
| JDBC | Database connectivity |
| MySQL | Database management |
| Maven | Dependency management |
| IntelliJ IDEA | Development environment |

## Project Structure

```text
employee-crud-management-system/
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/employee/
│   │           ├── Main.java
│   │           ├── dao/
│   │           │   └── EmployeeDAO.java
│   │           ├── model/
│   │           │   └── Employee.java
│   │           └── util/
│   │               └── DBConnection.java
│   └── test/
├── .mvn/
├── mvnw
├── mvnw.cmd
├── pom.xml
└── README.md
```

## Database Setup

1. Install and start MySQL Server.
2. Create a database named `employee_tracker`.
3. Create an `employees` table with the columns used by the application:
   - `employee_id`
   - `name`
   - `email`
   - `department`
   - `role`
4. Configure the JDBC connection for your local MySQL server.
5. Keep database credentials private. Do not commit passwords or other secrets to GitHub.

## How to Run

1. Clone or download this repository.
2. Open the project in IntelliJ IDEA.
3. Configure the MySQL connection for your environment.
4. Allow Maven to resolve the project dependencies.
5. Run `Main.java`.
6. Follow the console prompts to add, view, update, and delete employee records.

## Learning Outcomes

- Applying Object-Oriented Programming concepts in Java.
- Implementing Create, Read, Update, and Delete (CRUD) operations.
- Connecting a Java application to MySQL using JDBC.
- Using `PreparedStatement` for database operations.
- Managing project dependencies with Maven.

## Author

**Angelina Lakra**

## Project Status

Basic Employee CRUD functionality implemented.
