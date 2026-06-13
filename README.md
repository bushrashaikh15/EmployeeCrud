# EmployeeCrud - Spring Boot REST API

A complete CRUD (Create, Read, Update, Delete) REST API application for managing employee records built with Spring Boot.

## Features

- **Create** - Add new employees to the database
- **Read** - Retrieve employee details (single or all employees)
- **Update** - Modify existing employee information
- **Delete** - Remove employees from the database

## Technology Stack

- **Java 17** - Programming language
- **Spring Boot** - Application framework
- **Spring Data JPA** - Database operations
- **MySQL** - Database
- **Maven** - Dependency management

## How to Run

1. Configure database in `src/main/resources/application.properties`
2. Run `EmployeeCrudApplication.java`
3. Access API at `http://localhost:8080`

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/employees` | Get all employees |
| GET | `/api/employees/{id}` | Get employee by ID |
| POST | `/api/employees` | Create employee |
| PUT | `/api/employees/{id}` | Update employee |
| DELETE | `/api/employees/{id}` | Delete employee |

## Sample API Request (POST /api/employees)

```json
{
    "name": "John Doe",
    "email": "john.doe@example.com",
    "department": "IT",
    "salary": 75000.00
}
