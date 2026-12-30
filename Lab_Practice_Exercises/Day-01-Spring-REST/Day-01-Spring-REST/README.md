# Day 01 – Spring REST API Fundamentals

**Wipro TalentNext – Backend Hands-on Lab**

## Objective
Create a Spring Boot Student Management REST API and perform CRUD operations using HTTP methods.

## Student fields
- `studentId`
- `studentName`
- `department`
- `email`
- `marks`

## Technology
- Java 21
- Spring Boot 3.5.7
- Spring Web
- Maven
- Postman

## Important note
This first REST fundamentals exercise stores records in application memory so you can focus on REST endpoints and HTTP methods. Data resets when the application restarts. MySQL and JPA are intentionally reserved for Day 02.

## Run in Eclipse
1. Extract the ZIP.
2. Open Eclipse.
3. Select **File → Import → Maven → Existing Maven Projects**.
4. Browse to the extracted `Day-01-Spring-REST` folder.
5. Select the project and click **Finish**.
6. Wait for Maven dependencies to download.
7. Open `StudentManagementApplication.java`.
8. Right-click → **Run As → Java Application** (or Spring Boot App if available).

## Run from PowerShell
Open PowerShell in this project folder and run:

```powershell
java -version
.\mvnw.cmd spring-boot:run
```

If the project does not contain Maven Wrapper, install Maven and run `mvn spring-boot:run`, or run it from Eclipse as described above.

Application base URL: `http://localhost:8080`

## REST endpoints

| Method | URL | Purpose |
|---|---|---|
| GET | `/students` | Get all students |
| GET | `/students/{id}` | Get one student |
| POST | `/students` | Create a student |
| PUT | `/students/{id}` | Update a student |
| DELETE | `/students/{id}` | Delete a student |

### Example POST /students body

```json
{
  "studentName": "Neeraja Devi",
  "department": "CSE",
  "email": "neeraja@example.com",
  "marks": 91.5
}
```

## Test with Postman
1. Open Postman.
2. Select **Import**.
3. Choose `postman/Day-01-Student-REST.postman_collection.json`.
4. Run the requests in this order: GET all, GET by ID, POST, PUT, DELETE.
5. For a clean test, run GET all again after the changes.
6. Save screenshots of successful requests and responses in the `screenshots` folder.

## Expected behavior
- GET returns student records as JSON.
- POST creates a record and returns HTTP 201.
- PUT updates an existing record.
- DELETE removes an existing record.
- A request for a missing ID returns HTTP 404.

## Screenshots to capture
Create a `screenshots` folder and save:
- `01-get-all-students.png`
- `02-get-student-by-id.png`
- `03-post-create-student.png`
- `04-put-update-student.png`
- `05-delete-student.png`

Only add screenshots after you have run the application and observed the actual results.

## Submission checklist
- [ ] Application starts successfully.
- [ ] All five REST endpoints tested in Postman.
- [ ] Screenshots saved in `screenshots/`.
- [ ] Source code and Postman collection included.
- [ ] README updated with any environment-specific notes.
