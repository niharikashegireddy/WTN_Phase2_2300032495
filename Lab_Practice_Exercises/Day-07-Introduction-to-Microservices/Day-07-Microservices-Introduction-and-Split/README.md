# Day 7 – Introduction to Microservices and Convert Monolith into Microservices

## Syllabus requirements covered
1. Build a monolithic Student Management application containing Student, Course, Marks and Department modules.
2. Identify dependencies between the modules.
3. Include a monolithic architecture diagram.
4. Explain monolithic versus microservices architecture.
5. Create three independent Spring Boot applications:
   - Student Service – port 8081
   - Course Service – port 8082
   - Marks Service – port 8083
6. Give each service its own REST controller and service class.
7. Configure separate MySQL databases/schemas for each service.

## Prerequisites
- Java 17+
- Maven 3.8+
- MySQL 8+
- IDE such as IntelliJ IDEA, Eclipse or VS Code

## MySQL setup
Run `database/create-databases.sql` in MySQL. Update the username and password in each service's `application.properties` before starting it.

## Build and run
From this folder:
```bash
mvn clean install
```
Run each application from its module folder in a separate terminal:
```bash
cd student-service && mvn spring-boot:run
cd course-service && mvn spring-boot:run
cd marks-service && mvn spring-boot:run
```
The monolith can be run separately:
```bash
cd monolith && mvn spring-boot:run
```

## Service endpoints
| Application | Port | Base path | Example |
|---|---:|---|---|
| Monolith | 8080 | `/api` | `/api/students` |
| Student Service | 8081 | `/api/students` | `GET /api/students` |
| Course Service | 8082 | `/api/courses` | `GET /api/courses` |
| Marks Service | 8083 | `/api/marks` | `GET /api/marks` |

Each microservice includes POST, GET-all, GET-by-ID, PUT and DELETE endpoints. Use Postman to test them.

## Module dependencies identified
- Student records are the core identity records.
- Course records describe courses that students may enrol in.
- Marks records refer to a student and a course, so the Marks module logically depends on Student and Course identifiers.
- Department groups students and can be used to categorize courses.
- In the monolith, modules share one application and can call each other in-process.
- In the microservices version, each service owns its data and exposes APIs; cross-service calls are not implemented in this introductory exercise.

## Architecture
See `docs/monolith-architecture.md` and `docs/microservices-architecture.md`.

## Important scope note
This is the introductory split exercise. Service discovery, API Gateway, OpenFeign, JWT, Kafka and circuit breakers belong to later syllabus exercises, not this Day 7 project.
