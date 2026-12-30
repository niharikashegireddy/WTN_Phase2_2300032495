# Day 6 – API Documentation using OpenAPI

## Requirements covered
- Added Springdoc OpenAPI UI dependency.
- Documented GET, POST, PUT and DELETE endpoints.
- Added API summaries and descriptions.
- Documented path parameters, request body fields, validation constraints and response codes.
- Added API title, version, description and contact metadata.
- Included Swagger UI and raw OpenAPI JSON endpoints.

## Run
Requirements: Java 17+ and Maven.

```bash
mvn clean test
mvn spring-boot:run
```

Open Swagger UI: http://localhost:8080/swagger-ui.html  
Open OpenAPI JSON: http://localhost:8080/v3/api-docs

## API endpoints
| Method | Endpoint | Purpose |
|---|---|---|
| POST | `/api/students` | Create a student (201; invalid data 400) |
| GET | `/api/students` | List students (200) |
| GET | `/api/students/{id}` | Get one student (200; missing ID 404) |
| PUT | `/api/students/{id}` | Update a student (200; invalid data 400; missing ID 404) |
| DELETE | `/api/students/{id}` | Delete a student (204; missing ID 404) |

## Sample POST/PUT request
```json
{
  "studentName": "Asha Kumar",
  "department": "CSE",
  "email": "asha@example.com",
  "marks": 88.5
}
```

## Test in Swagger UI
1. Start the application.
2. Open `/swagger-ui.html`.
3. Expand the Students group.
4. Try POST with the sample JSON.
5. Copy the returned `studentId`, then try GET by ID, PUT and DELETE.
6. Try marks outside 0–100 or an invalid email to observe validation responses.

## Scope note
This day's exercise uses an in-memory store so OpenAPI documentation can be practiced without database setup. Records reset when the application restarts.
