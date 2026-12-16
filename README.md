# Student Management System

A web-based Student Management System built using Java, Spring Boot, Spring Data JPA, MySQL, and Thymeleaf.

## Project Overview

The Student Management System is designed to simplify student record management through a web interface. It allows users to manage student information, search records, and monitor student statistics through a dashboard.

## Features

- Add new student records.
- View all student records.
- Edit existing student details.
- Delete student records.
- Search students by name.
- Dashboard displaying total students.
- New students count for the last 7 days.
- MySQL database integration.

## Technologies Used

- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- Thymeleaf
- HTML
- CSS
- Maven
- Git and GitHub

## Project Structure

```text
student-management-web/
├── src/
│   ├── main/
│   │   ├── java/
│   │   └── resources/
│   └── test/
├── .gitignore
├── mvnw
├── mvnw.cmd
├── pom.xml
└── README.md
```

## Prerequisites

- Java JDK
- MySQL Server
- Git

## Database Configuration

1. Create a MySQL database named `student_management`.
2. Configure the database connection in `src/main/resources/application.properties`.
3. Set the `DB_PASSWORD` environment variable to your MySQL password.

## Running the Application

Clone the repository:

```bash
git clone YOUR_GITHUB_REPOSITORY_URL
```

Navigate into the project:

```bash
cd student-management-web
```

Build the application:

```bash
.\mvnw.cmd package
```

Run the application:

```bash
.\mvnw.cmd spring-boot:run
```

Open your browser:

```text
http://localhost:8080
```

## Learning Outcomes

This project demonstrates practical implementation of:

- Java application development.
- Spring Boot architecture.
- Database connectivity using MySQL.
- CRUD operations.
- MVC architecture.
- Maven project management.
- Version control using Git and GitHub.

## Author

Harshavardhan

B.Tech – Computer Science and Engineering
