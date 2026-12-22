# Employee API (No Database)

A simple Spring Boot REST API using hardcoded in-memory employee data. No database or database configuration is required.

## Requirements
- JDK 8 or later
- Maven 3.6+
- Internet access for the first Maven dependency download

## Run
From the project root:

```bash
mvn spring-boot:run
```

Or build and run the JAR:

```bash
mvn clean package
java -jar target/employee-api-0.0.1-SNAPSHOT.jar
```

Base URL: `http://localhost:8080`

## API endpoints

| Method | URL | Description |
|---|---|---|
| GET | `/api/employees` | Get all employees |
| GET | `/api/employees/1` | Get employee by ID |
| POST | `/api/employees` | Add an employee |
| PUT | `/api/employees/1` | Update an employee |
| DELETE | `/api/employees/1` | Delete an employee |
| GET | `/api/employees/search?designation=Java%20Developer` | Search by designation |
| GET | `/api/employees/salary?greaterThan=50000` | Employees earning more than amount |
| GET | `/api/employees/count` | Employee count |
| GET | `/api/employees/highest-paid` | Highest-paid employee |

## Sample POST / PUT JSON

```json
{
  "id": 4,
  "name": "Mahesh",
  "designation": "Backend Developer",
  "salary": 60000
}
```

## Notes
- The initial employee list is created in `EmployeeService`.
- Changes are held in application memory only and are lost when the application restarts.
- Adding an employee with an existing ID returns HTTP 409 Conflict.
- A missing employee returns HTTP 404 Not Found.
- Deleting an employee successfully returns HTTP 204 No Content.
