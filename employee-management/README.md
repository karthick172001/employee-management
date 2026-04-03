# Employee Management System

A RESTful backend application built with **Spring Boot** and **Spring Data JPA** to manage employees, departments, and salary information with clean REST API design and structured JSON responses.

## Tech Stack

| Layer | Technology |
|-------|-----------|
| Language | Java 17 |
| Framework | Spring Boot 3.2 |
| ORM | Spring Data JPA + Hibernate |
| Database | H2 (Dev) / MySQL (Prod) |
| Build Tool | Maven |

## Features

- Full CRUD operations for Employees and Departments
- Department-wise employee filtering
- Salary range filtering
- Salary summary per department (total, average, min, max)
- Spring Profiles for Dev and Prod environments
- Global exception handling with clean JSON error responses
- Request payload validation using Jakarta Validation

## Project Structure

```
src/main/java/com/karthick/employeemgmt/
├── controller/      # REST API controllers
├── dto/             # Request/Response DTOs
├── entity/          # JPA entities
├── exception/       # Custom exceptions + global handler
├── repository/      # Spring Data JPA repositories
└── service/         # Business logic
```

## Getting Started

### Prerequisites
- Java 17+
- Maven 3.8+
- (Optional) MySQL 8+ for production profile

### Run (Dev - H2)
```bash
git clone https://github.com/karthick172001/employee-management.git
cd employee-management
mvn spring-boot:run
```

Server starts on `http://localhost:8081`
H2 Console: `http://localhost:8081/h2-console`

## API Endpoints

### Departments
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/departments` | Create department |
| GET | `/api/departments` | Get all departments |
| GET | `/api/departments/{id}` | Get department by ID |
| PUT | `/api/departments/{id}` | Update department |
| DELETE | `/api/departments/{id}` | Delete department |

### Employees
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/employees` | Create employee |
| GET | `/api/employees` | Get all employees |
| GET | `/api/employees/{id}` | Get employee by ID |
| GET | `/api/employees/department/{id}` | Get employees by department |
| GET | `/api/employees/designation/{name}` | Get by designation |
| GET | `/api/employees/salary-range?min=&max=` | Filter by salary range |
| GET | `/api/employees/department/{id}/salary-summary` | Salary summary |
| PUT | `/api/employees/{id}` | Update employee |
| DELETE | `/api/employees/{id}` | Delete employee |

## Sample Requests

### Create Department
```json
POST /api/departments
{
  "name": "Engineering",
  "description": "Software Engineering team"
}
```

### Create Employee
```json
POST /api/employees
{
  "firstName": "Karthikeyan",
  "lastName": "G",
  "email": "karthikeyan@example.com",
  "phone": "9094960788",
  "designation": "Java Developer",
  "salary": 75000.00,
  "joiningDate": "2023-07-01",
  "departmentId": 1
}
```

### Salary Summary Response
```json
{
  "success": true,
  "message": "Salary summary fetched",
  "data": {
    "departmentName": "Engineering",
    "totalEmployees": 5,
    "totalSalary": 375000.00,
    "averageSalary": 75000.00,
    "minSalary": 50000.00,
    "maxSalary": 100000.00
  }
}
```

## Author

**Karthikeyan G** — Java Backend Developer  
[LinkedIn](https://linkedin.com/in/karthikeyan172001) | [GitHub](https://github.com/karthick172001)
