# Employee Management System

## Overview

This project is an Employee Management System built using Java. It allows users to manage employee records, including adding, updating, and retrieving employee information.

## Features

- Add new employees
- Update existing employee details
- Retrieve employee information
- Print employee results

## Project Structure

```
.
├── pom.xml
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/
│   │           └── ilia/
│   │               └── JdbcProjects/
│   │                   └── employeeManagment/
│   │                       ├── Employee.java
│   │                       ├── EmployeeDTO.java
│   │                       ├── EmployeeManager.java
│   │                       ├── PrintResult.java
│   │                       └── Utils.java
│   └── test/
│       └── java/
│           └── com/
│               └── ilia/
│                   └── AppTest.java
```

## Getting Started

1. Clone the repository:
   ```bash
   git clone <repository-url>
   cd <repository-directory>
   ```
2. Build the project using Maven:
   ```bash
   mvn clean install
   ```
3. Run the application:
   ```bash
   java -cp target/classes com.ilia.JdbcProjects.employeeManagment.App
   ```

## Dependencies

- Java 11 or higher
- Maven

## Acknowledgments

- Thanks to all contributors and libraries used in this project.
