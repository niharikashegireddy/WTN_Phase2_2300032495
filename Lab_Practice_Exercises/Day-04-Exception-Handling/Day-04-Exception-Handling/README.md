# Day 04 – Exception Handling and REST API Validation

## Lab requirements covered
- Custom exceptions: `StudentNotFoundException`, `DuplicateStudentException`, `InvalidMarksException`.
- Global exception handling using `@RestControllerAdvice` and `@ExceptionHandler`.
- Validation using `@Valid` and Bean Validation annotations:
  - Student name cannot be empty (`@NotBlank`).
  - Email must be valid (`@Email`).
  - Marks must be between 0 and 100 (`@Min`, `@Max`).

## Project note
This focused Day 4 exercise uses an in-memory collection so you can practise exception handling and validation without needing to configure MySQL. It is a separate exercise project and does not overwrite Day 2 or Day 3.

## Run in STS/Eclipse
1. Extract the folder `Day-04-Exception-Handling`.
2. Import it using **File → Import → Maven → Existing Maven Projects**.
3. Select the extracted folder and finish.
4. Run `ExceptionHandlingApplication.java` as a Spring Boot App.
5. Base URL: `http://localhost:8080`.

## API endpoints
| Method | URL | Purpose |
|---|---|---|
| GET | `/students` | List students |
| GET | `/students/1` | Get existing student |
| GET | `/students/999` | Trigger StudentNotFoundException |
| POST | `/students` | Create student |
| PUT | `/students/1` | Update student |
| DELETE | `/students/1` | Delete student |

The application starts with sample student ID `1`.

## Valid POST request
POST `http://localhost:8080/students`
Header: `Content-Type: application/json`
```json
{
  "studentName": "Ravi Kumar",
  "email": "ravi@example.com",
  "marks": 85
}
```
Expected: HTTP `201 Created` and the created student with a generated ID.

## Test validation errors
Try these request bodies with POST `/students`.

Empty name:
```json
{"studentName":"","email":"ravi@example.com","marks":85}
```
Invalid email:
```json
{"studentName":"Ravi","email":"not-an-email","marks":85}
```
Marks above 100:
```json
{"studentName":"Ravi","email":"ravi2@example.com","marks":120}
```
Marks below 0:
```json
{"studentName":"Ravi","email":"ravi3@example.com","marks":-5}
```
Missing marks:
```json
{"studentName":"Ravi","email":"ravi4@example.com"}
```
Validation errors return HTTP `400 Bad Request` with a `validationErrors` object.

## Test custom exceptions
- Student not found: GET `/students/999` → HTTP 404.
- Duplicate student: first POST a student with an email, then POST another student with the same email → HTTP 409.
- Invalid marks: the `@Min`/`@Max` validation returns HTTP 400 before service execution. The service also checks the range and throws `InvalidMarksException` for direct service calls or future non-controller callers.

## Example error response
```json
{
  "status": 404,
  "error": "Not Found",
  "message": "Student not found with ID: 999",
  "path": "/students/999",
  "timestamp": "..."
}
```

## Run tests
In a terminal inside the project:
`mvn test`

## Submission checklist
- [ ] Application starts successfully.
- [ ] Test GET, POST, PUT and DELETE endpoints.
- [ ] Test empty student name and invalid email.
- [ ] Test marks below 0 and above 100.
- [ ] Test missing student ID.
- [ ] Test duplicate email.
- [ ] Run JUnit tests.
- [ ] Save screenshots in a `screenshots` folder.
- [ ] Commit `Day-04-Exception-Handling` to GitHub.
