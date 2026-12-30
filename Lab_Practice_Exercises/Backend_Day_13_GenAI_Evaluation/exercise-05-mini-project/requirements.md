# Exercise 5 — Backend mini-project

## Project title
Student Management Microservices Application

## Required components
- Student Registration Service
- Course Management Service
- Marks Management Service
- Eureka Server
- API Gateway
- Resilience4J
- Kafka integration
- MySQL database
- Swagger API documentation
- JUnit and Mockito testing

## Suggested service responsibilities
### Student Registration Service
Create, retrieve, update and delete student records. Publish a student registration event to Kafka.

### Course Management Service
Manage course records and expose course REST APIs.

### Marks Management Service
Manage student marks and consume student registration events where required by the project design.

### Eureka Server
Register and discover the microservices.

### API Gateway
Provide a single entry point and route requests to the relevant service using service discovery.

### Resilience4J
Protect a service-to-service call with a circuit breaker and a fallback response.

## Suggested API contract
| Service | Method | Endpoint | Purpose |
|---|---|---|---|
| Student | POST | /api/students | Register student |
| Student | GET | /api/students | List students |
| Student | GET | /api/students/{id} | Get student |
| Student | PUT | /api/students/{id} | Update student |
| Student | DELETE | /api/students/{id} | Delete student |
| Course | POST | /api/courses | Create course |
| Course | GET | /api/courses | List courses |
| Course | GET | /api/courses/{id} | Get course |
| Marks | POST | /api/marks | Add marks |
| Marks | GET | /api/marks/student/{studentId} | Get marks for student |

## Suggested architecture flow
Client → API Gateway → target microservice.
Services register with Eureka. Student Service may call Course Service using OpenFeign and service discovery. Student Service publishes registration events to Kafka; Marks Service consumes the event. Each service uses MySQL persistence. Swagger documents APIs; JUnit/Mockito validate service behavior.

## Evaluation demonstration
1. Introduce the project and problem statement.
2. Explain the architecture diagram.
3. Show database design.
4. Demonstrate REST APIs through the gateway.
5. Demonstrate microservices communication.
6. Show Kafka event publication/consumption.
7. Demonstrate circuit breaker behavior.
8. Show Swagger documentation.
9. Run JUnit and Mockito tests.
10. Show the GitHub repository and submission artifacts.

## Required submission
- Complete source code
- GitHub repository URL
- Postman collection
- Database scripts
- Architecture diagram
