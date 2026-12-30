# Day 09 architecture

```text
Client / Postman
      |
      v
API Gateway :8080
      |  (Eureka lookup + Spring Cloud LoadBalancer)
      +---- /api/students/** ---> STUDENT-SERVICE :8081
      +---- /api/courses/**  ---> COURSE-SERVICE  :8082
      +---- /api/marks/**    ---> MARKS-SERVICE   :8083

Eureka Discovery Server :8761
  registers and resolves the three service IDs above
```

The Gateway routes requests by path. `lb://SERVICE-ID` asks Spring Cloud LoadBalancer
to resolve a healthy service instance from Eureka rather than hard-coding a host.
