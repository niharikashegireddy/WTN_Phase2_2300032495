# Day 10 – Circuit Breaker using Resilience4J

## Syllabus exercises covered
1. Integrate Resilience4J into Student Service.
2. Configure a circuit breaker, failure threshold, wait duration and fallback method.
3. Simulate Course Service failure.
4. Verify the fallback response.
5. Observe CLOSED, OPEN and HALF_OPEN states.

## Project layout
- `student-service`: port 8081; calls Course Service through Eureka + OpenFeign and protects the call with Resilience4J.
- `course-service`: port 8082; sample dependency used to demonstrate success and failure.
- Eureka server from Day 08: port 8761.

## Prerequisites and startup
Use JDK 17+ and Maven 3.9+. Start the Day 08 Eureka server first.
Then run Course Service:
```bash
cd course-service
mvn spring-boot:run
```
In another terminal run Student Service:
```bash
cd student-service
mvn spring-boot:run
```
Check Eureka dashboard at `http://localhost:8761`.

## Normal successful call
```http
GET http://localhost:8081/api/student-courses
```
Expected: list of sample courses from Course Service.

## Simulate dependency failure
Stop Course Service (port 8082), then call the same Student Service endpoint repeatedly.
After at least 3 recorded calls, the configured failure threshold can open the circuit.
The fallback response contains:
`Course service temporarily unavailable - fallback response`

Configuration in Student Service `application.yml`:
- sliding window size: 5 calls
- minimum calls before evaluation: 3
- failure rate threshold: 50%
- open-state wait duration: 10 seconds
- half-open permitted calls: 2
These are lab demonstration values, not production recommendations.

## Observe circuit breaker states
Use:
```http
GET http://localhost:8081/actuator/health
GET http://localhost:8081/actuator/circuitbreakers
GET http://localhost:8081/actuator/circuitbreakerevents
```
State meanings:
- CLOSED: calls are allowed and failures are monitored.
- OPEN: calls are short-circuited and fallback is used.
- HALF_OPEN: a limited number of trial calls are permitted after the wait duration.

After the wait duration, restart Course Service and make trial calls. With automatic transition enabled, the circuit moves to HALF_OPEN; successful permitted calls can close it again.

## Postman
Import `postman/Day-10-Circuit-Breaker.postman_collection.json`.
Run the calls before and after stopping Course Service. Save screenshots of the normal response,
fallback response and circuit breaker state/events.

## Important notes
- The Student Service Feign client expects Course Service at `/api/courses`.
- If using your own Day 08 Course Service, keep its Eureka service ID `COURSE-SERVICE` and endpoint path, or adjust `@FeignClient`.
- Resilience4J fallback method must have the same method arguments plus a final exception parameter.
- For real deployments, tune thresholds using observed traffic and failure behavior.
