# Spring Boot CRUD Operation Example (Employee Management)

## Project Setup (Spring Initializr)

This project was generated using [Spring Initializr](https://start.spring.io/):

- **Project:** Maven
- **Language:** Java
- **Spring Boot Version:** 3.x (or latest stable)
- **Group:** com.practice
- **Artifact:** CrudOperation
- **Name:** CrudOperation
- **Package name:** com.practice.CrudOperation
- **Packaging:** Jar
- **Java Version:** 17 (or compatible)

### Dependencies Added

- Spring Web
- Spring Data JPA
- H2 Database

You can generate a similar project by visiting [https://start.spring.io/](https://start.spring.io/), selecting the above options, and downloading the generated zip file. Then, extract and open it in your IDE.

## Problem Statement

Design and implement a RESTful CRUD (Create, Read, Update, Delete) API for managing Employee records using Spring Boot. The application should use an in-memory H2 database and expose endpoints to:

- Create a new employee
- Retrieve all employees
- Retrieve a single employee by ID
- Update an existing employee
- Delete an employee by ID

Each employee should have the following fields:

- `id` (Long, auto-generated)
- `name` (String, required)
- `role` (String, required)
- `email` (String, required)

## Implementation Details

- **Spring Boot** is used as the application framework.
- **Spring Data JPA** is used for ORM and repository abstraction.
- **H2 Database** is used as an in-memory database for development and testing.
- **REST Controller** exposes endpoints under `/api/employees`.
- **Service Layer** encapsulates business logic.
- **Sample Data** is loaded at startup for demonstration.

### Endpoints (with localhost URLs)

- `GET http://localhost:8080/api/employees` — List all employees
- `GET http://localhost:8080/api/employees/{id}` — Get employee by ID
- `POST http://localhost:8080/api/employees` — Create new employee
- `PUT http://localhost:8080/api/employees/{id}` — Update employee
- `DELETE http://localhost:8080/api/employees/{id}` — Delete employee
- `GET http://localhost:8080/api/employees/paginated?page=0&size=5` — List employees with pagination

### Sample curl commands (for Postman or CLI)

**List all employees:**

```sh
curl -X GET http://localhost:8080/api/employees
```

**Get employee by ID:**

```sh
curl -X GET http://localhost:8080/api/employees/1
```

**Create new employee:**

```sh
curl -X POST http://localhost:8080/api/employees \
	-H "Content-Type: application/json" \
	-d '{"name": "John Doe", "role": "Developer", "email": "john.doe@example.com"}'
```

**Update employee:**

```sh
curl -X PUT http://localhost:8080/api/employees/1 \
	-H "Content-Type: application/json" \
	-d '{"name": "Jane Doe", "role": "Lead", "email": "jane.doe@example.com"}'
```

**Delete employee:**

```sh
curl -X DELETE http://localhost:8080/api/employees/1
```

**List employees with pagination:**

```sh
curl -X GET "http://localhost:8080/api/employees/paginated?page=0&size=5"
```

### H2 Console Access

- The H2 database console is enabled for development.
- Access it at: [http://localhost:8080/h2-console](http://localhost:8080/h2-console)
- JDBC URL: `jdbc:h2:mem:testdb`
- Username: `sa`
- Password: _(leave blank)_

## How to Run

1. Build and run the Spring Boot application (`mvn spring-boot:run` or run from your IDE).
2. Use any REST client (Postman, curl, etc.) to interact with the API endpoints.
3. Access the H2 console at `/h2-console` for direct database inspection.

---

This project is suitable for SDE interviews (5+ years) and demonstrates best practices in layered architecture, exception handling, and use of Spring Boot features.
