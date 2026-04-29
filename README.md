# Student Management System

## Overview

The Student Management System is a web application designed to manage student records efficiently. It provides functionality to perform CRUD operations along with features such as search, filtering, pagination, and validation.

The project follows a structured layered architecture and demonstrates integration between a Spring Boot backend and a dynamic JavaScript-based frontend.

---

## Key Features

* Create, update, and delete student records
* Search functionality with case-insensitive matching
* Filter records based on gender
* Pagination for handling large datasets
* Client-side and server-side validation
* Dynamic UI updates using Fetch API

---

## Technology Stack

### Backend

* Java
* Spring Boot
* Spring Data JPA
* MySQL

### Frontend

* HTML
* CSS
* JavaScript (Fetch API)

---

## Architecture

The application follows a layered architecture:

```text
Controller → Service → Repository → Database
```

* **Controller**: Handles HTTP requests and responses
* **Service**: Contains business logic
* **Repository**: Manages database operations using Spring Data JPA
* **Entity**: Represents the database model

---

## Core Concepts Implemented

* REST API development using Spring Boot
* Data handling using `@RequestBody`, `@RequestParam`, and `@PathVariable`
* Pagination using `Page` and `Pageable`
* Custom query methods in Spring Data JPA
* Separation of concerns through layered architecture
* Client-server communication using Fetch API

---

## Project Structure

```text
src/
 ├── controller/
 ├── service/
 ├── repository/
 ├── entity/
```

---

## How to Run

1. Clone the repository:

   ```bash
   git clone https://github.com/ved-1046/student_management.git
   ```

2. Open the project in your IDE (IntelliJ recommended)

3. Configure MySQL database in `application.properties`

4. Run the Spring Boot application

5. Open in browser:

   ```
   http://localhost:8080
   ```

---

## Future Enhancements

* Implementation of authentication and authorization
* Integration of Spring Security
* Global exception handling
* UI improvements

---

## Author

Vedika Tamshetti
