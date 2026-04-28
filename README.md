# Student Management System

A web-based application built using Spring Boot and MySQL to manage student records and perform basic authentication.

The project demonstrates a layered architecture and implements core CRUD operations with a simple login feature.

---

## Features

### Student Management

* Add new student records
* View all students
* Update student details
* Delete student records

### Login System

* User login with username and password
* Credentials validated using database

---

## Architecture Overview

The application follows standard Spring Boot layering:

* Controller Layer – Handles HTTP requests
* Service Layer – Contains business logic
* Repository Layer – Interacts with the database
* Model Layer – Defines entities (Student, User)

---

## Technology Stack

* Backend: Spring Boot
* Database: MySQL
* ORM: Spring Data JPA
* Frontend: HTML with basic scripting for API interaction

---

## Project Structure

```
student_management/
│
├── src/main/java/student_management/stdb/
│   ├── controller/
│   │   ├── StudentController.java
│   │   └── UserController.java
│   │
│   ├── service/
│   │   ├── StudentService.java
│   │   └── UserService.java
│   │
│   ├── repository/
│   │   ├── StudentRepository.java
│   │   └── UserRepository.java
│   │
│   ├── model/
│   │   ├── Student.java
│   │   └── User.java
│   │
│   └── StdbApplication.java
│
├── src/main/resources/
│   ├── templates/
│   │   └── index.html
│   └── application.properties
```

---

## Setup Instructions

### 1. Clone the repository

```bash
git clone https://github.com/your-username/student_management.git
cd student_management
```

### 2. Configure MySQL

Create database:

```sql
CREATE DATABASE studentdb;
```

Update application.properties:

```
spring.datasource.url=jdbc:mysql://localhost:3306/studentdb
spring.datasource.username=root
spring.datasource.password=yourpassword

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

### 3. Run the application

Run:

```
StdbApplication.java
```

### 4. Access the application

Open in browser:

```
http://localhost:8080
```

---

## API Endpoints

### Student APIs

| Method | Endpoint     | Description      |
| ------ | ------------ | ---------------- |
| POST   | /add         | Add new student  |
| GET    | /students    | Get all students |
| PUT    | /update/{id} | Update student   |
| DELETE | /delete/{id} | Delete student   |

### Login API

| Method | Endpoint | Description       |
| ------ | -------- | ----------------- |
| POST   | /login   | Authenticate user |

---

## Sample Request (Login)

```json
{
  "username": "admin",
  "password": "123"
}
```

---

## Limitations

* Passwords are stored in plain text
* No session or token-based authentication
* Login is for demonstration purposes only

---

## Future Enhancements

* Implement secure authentication using Spring Security
* Add password encryption
* Add user registration
* Improve UI
* Add search and filtering
* Pagination support

---

## Author

Vedika Tamshetti

---

## Summary

This project demonstrates CRUD operations using Spring Boot, database integration with MySQL, REST API development, and layered architecture design.
