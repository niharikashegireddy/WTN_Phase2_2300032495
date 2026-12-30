# Wipro TalentNext – Day 08: Convert Monolith into Microservices

## Syllabus scope
Create three independent Spring Boot applications:
1. Student Service – port 8081
2. Course Service – port 8082
3. Marks Service – port 8083

Exercises:
- Create independent Spring Boot projects.
- Create separate REST controllers and service classes.
- Configure separate databases or schemas.
- Test each service independently using Postman.

This lab deliberately does **not** add Eureka, API Gateway, OpenFeign, Kafka, or Resilience4J. Those belong to later syllabus days.

## Prerequisites
- JDK 17+
- Maven 3.9+
- Postman
- MySQL 8+ (optional; H2 is used by default for easy local execution)

## Run the services
Open three terminals from this folder.

Terminal 1:
```bash
cd student-service
mvn spring-boot:run
```
Terminal 2:
```bash
cd course-service
mvn spring-boot:run
```
Terminal 3:
```bash
cd marks-service
mvn spring-boot:run
```

All services use H2 in-memory databases by default, keeping their data stores isolated. Each service has its own database configuration and console:
- Student: http://localhost:8081/h2-console
- Course: http://localhost:8082/h2-console
- Marks: http://localhost:8083/h2-console

JDBC URLs are shown in each `application.properties` file. H2 console JDBC URL is `jdbc:h2:mem:studentdb`, `jdbc:h2:mem:coursedb`, or `jdbc:h2:mem:marksdb`; username `sa`, blank password.

## Test
Import `postman/Day-08-Microservices.postman_collection.json` into Postman. Run requests against each service independently.

Quick checks:
- `GET http://localhost:8081/students`
- `GET http://localhost:8082/courses`
- `GET http://localhost:8083/marks`

## MySQL option
Each service is configured with its own H2 database by default. To use MySQL, create three databases:
```sql
CREATE DATABASE student_service_db;
CREATE DATABASE course_service_db;
CREATE DATABASE marks_service_db;
```
Then update the corresponding service's `application.properties` with its own JDBC URL, MySQL username/password, and MySQL driver dependency. Do not point all services to one shared schema. The separate H2 configurations demonstrate the required database isolation without needing MySQL for the first run.

## Architecture
See `docs/architecture.md` and `docs/monolith-vs-microservices.md`.

## Submission checklist
See `submission/checklist.md`. Capture screenshots of each service running and successful Postman CRUD requests. Commit each service and supporting material to GitHub.
