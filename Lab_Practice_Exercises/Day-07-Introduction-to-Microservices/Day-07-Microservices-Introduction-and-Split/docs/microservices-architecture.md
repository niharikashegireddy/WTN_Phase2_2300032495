# Microservices architecture

```text
            Client / Postman
             /      |      \
            v       v       v
       Student    Course   Marks
       Service    Service  Service
       :8081      :8082    :8083
          |          |        |
          v          v        v
       student_   course_   marks_
       service_db service_db service_db
```

Each service is a separate Spring Boot application with its own controller, service, repository and database schema. The services can be deployed and changed independently. Communication between services is intentionally left for the later service-communication lab.
