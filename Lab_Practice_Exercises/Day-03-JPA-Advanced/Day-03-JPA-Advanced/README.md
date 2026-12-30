# Day 03 – Spring Data JPA Advanced Operations

## Lab requirements covered
1. Pagination: display students page by page.
2. Sorting: sort students by name and by marks.
3. Retrieve students belonging to a particular department.
4. Entity relationships:
   - Student–Address: One-to-One
   - Department–Students: One-to-Many (with Student owning the Many-to-One side)
   - Students–Courses: Many-to-Many
5. Custom JPQL queries.

## Requirements
- Java 17+
- Maven
- MySQL 8+
- Postman (or another REST client)

## Run
1. Create the database, or let the configured URL create it:
   `CREATE DATABASE studentdb;`
2. Set your MySQL password in `src/main/resources/application.properties`, or set environment variable `DB_PASSWORD`.
3. Import this folder as an Existing Maven Project in STS/Eclipse.
4. Run `JpaAdvancedApplication.java`.
5. Base URL: `http://localhost:8080`

## Create sample department and courses
POST `/departments`
```json
{"departmentName":"Computer Science"}
```
POST `/courses`
```json
{"courseName":"Java"}
```
POST `/courses`
```json
{"courseName":"Database Systems"}
```
Note the IDs returned by these requests.

## Create students
POST `/students` (replace departmentId and courseIds with IDs returned above):
```json
{
  "studentName": "Ananya",
  "email": "ananya@example.com",
  "marks": 91,
  "department": {"departmentId": 1},
  "address": {
    "street": "MG Road",
    "city": "Vijayawada",
    "state": "Andhra Pradesh"
  },
  "courses": [{"courseId": 1}, {"courseId": 2}]
}
```
Create several students with different names, marks, departments and courses to see pagination and sorting.

## Test the required operations
| Requirement | Request |
|---|---|
| List all students | GET `/students` |
| Pagination, first page, 5 records | GET `/students/page?page=0&size=5` |
| Second page | GET `/students/page?page=1&size=5` |
| Sort by name ascending | GET `/students/sort/name?page=0&size=5` |
| Sort by marks descending | GET `/students/sort/marks?page=0&size=5` |
| Students in a department | GET `/students/department/Computer%20Science?page=0&size=5` |
| JPQL: students enrolled in Java | GET `/students/search/course/Java` |
| JPQL: marks between 60 and 90 | GET `/students/search/marks?min=60&max=90` |

## Verify in MySQL
```sql
USE studentdb;
SHOW TABLES;
SELECT * FROM students;
SELECT * FROM department;
SELECT * FROM address;
SELECT * FROM course;
SELECT * FROM student_courses;
```
Hibernate creates/updates tables from the entity mappings because `ddl-auto=update` is configured.

## Relationship explanation
- One-to-One: each Student references one Address using `address_id`.
- One-to-Many: one Department can be referenced by many Students through `department_id`.
- Many-to-Many: a join table named `student_courses` connects Students and Courses.

## Submission checklist
- [ ] Run the application successfully.
- [ ] Add at least 6 students across at least 2 departments.
- [ ] Test both pagination pages.
- [ ] Test sorting by name and marks.
- [ ] Test department filtering.
- [ ] Test both JPQL search endpoints.
- [ ] Verify the generated tables and records in MySQL.
- [ ] Save screenshots in a `screenshots` folder.
- [ ] Commit this `Day-03-JPA-Advanced` folder to GitHub.

## Notes
- Pagination page numbers start at 0.
- If you use a different MySQL username/password, update the properties.
- The API expects related department/course IDs to exist before they are referenced by a student.
