# Backend Day 09 — Netflix OSS and Spring Cloud

This is an individual Maven multi-module starter implementation for the Day 09 lab.

## Modules
- `eureka-server` — Eureka registry, port 8761.
- `student-service` — Student REST API, port 8081; uses OpenFeign to call Course Service by service name.
- `course-service` — Course REST API, port 8082.
- `marks-service` — Marks REST API, port 8083.

## Requirements
Java 17+, Maven 3.9+, internet access for Maven dependency download.

## Run
From this folder, open four terminals and run:
1. `mvn -pl eureka-server spring-boot:run`
2. `mvn -pl course-service spring-boot:run`
3. `mvn -pl marks-service spring-boot:run`
4. `mvn -pl student-service spring-boot:run`

Open Eureka dashboard: http://localhost:8761

## Test endpoints
- `GET http://localhost:8081/api/students`
- `GET http://localhost:8081/api/students/1/course`
- `GET http://localhost:8082/api/courses/1`
- `GET http://localhost:8083/api/marks/1`

The student-to-course call is load-balanced through Eureka using OpenFeign.
The data is in-memory demo data so the exercise can focus on service discovery and communication.

## Day 09 exercise checklist
1. Create Eureka Discovery Server — implemented.
2. Register Student Service — implemented.
3. Register Course Service — implemented.
4. Register Marks Service — implemented.
5. Verify registered services in Eureka dashboard — follow the run steps.
6. Implement service-to-service communication with Spring Cloud LoadBalancer and OpenFeign — implemented in Student Service.

This is a training starter source project. Run it in your environment and complete the verification steps; it has not been executed in this chat environment.
