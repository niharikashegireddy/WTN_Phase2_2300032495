# Day 09 – Spring Cloud Gateway

## Syllabus coverage
1. Create an API Gateway Spring Boot application.
2. Route `/api/students/**` to Student Service, `/api/courses/**` to Course Service,
   and `/api/marks/**` to Marks Service.
3. Send client requests through the Gateway.
4. Use Eureka-based service discovery (`lb://...`) for routing.
5. Compare direct service access with Gateway access.

## Requirements
- JDK 17+
- Maven 3.9+
- Day 08 Eureka server and Student, Course, Marks services
- Service IDs registered in Eureka must be `STUDENT-SERVICE`, `COURSE-SERVICE`,
  and `MARKS-SERVICE` (case-insensitive in Eureka in normal setups).

## Run order
1. Start Eureka on `http://localhost:8761`.
2. Start Student Service on 8081, Course Service on 8082, and Marks Service on 8083.
3. Confirm all three services appear on the Eureka dashboard.
4. From this folder run `mvn spring-boot:run`.
5. Open `http://localhost:8080/actuator/health` and
   `http://localhost:8080/actuator/gateway/routes`.

## Test through Gateway
Import `postman/Day-09-Gateway.postman_collection.json` into Postman.
Run the Students, Courses and Marks requests against port 8080.

Expected routing:
- `GET http://localhost:8080/api/students` → Student Service
- `GET http://localhost:8080/api/courses` → Course Service
- `GET http://localhost:8080/api/marks` → Marks Service

Use the same HTTP method, body and path suffix as the corresponding backend endpoint.
The Gateway intentionally preserves the incoming path. Ensure backend controllers expose
these matching `/api/...` paths; if your Day 08 controllers use different base paths,
adjust the route predicates or add a `RewritePath` filter.

## Compare direct and Gateway access
| Purpose | Direct | Through Gateway |
|---|---|---|
| Students | `http://localhost:8081/api/students` | `http://localhost:8080/api/students` |
| Courses | `http://localhost:8082/api/courses` | `http://localhost:8080/api/courses` |
| Marks | `http://localhost:8083/api/marks` | `http://localhost:8080/api/marks` |

Direct access bypasses the Gateway. Gateway access gives clients one entry point and
uses Eureka discovery plus load balancing to find service instances.

## Troubleshooting
- 503: check that the service is running and registered in Eureka.
- 404: confirm the backend controller path matches the forwarded path.
- Gateway fails to start: verify the Spring Boot / Spring Cloud versions and that this
  is the reactive Spring Cloud Gateway starter (not a servlet MVC application).
- Service ID mismatch: update each `lb://...` URI to the exact `spring.application.name`
  configured in that service.

## Deliverables
- Working Gateway source code
- Screenshot of Eureka showing all three services and Gateway
- Postman screenshots for each Gateway route
- Short comparison of direct access versus Gateway access
- Git commit in your `Lab_Practice_Exercises` repository
