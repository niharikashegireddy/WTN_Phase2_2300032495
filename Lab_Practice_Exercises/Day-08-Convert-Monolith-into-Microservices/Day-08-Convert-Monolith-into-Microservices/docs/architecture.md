# Day 08 Architecture

## Before: monolithic application
One Spring Boot application contains Student, Course, and Marks modules. They share one deployment unit and commonly share one database/schema. A change to one module can require rebuilding and redeploying the whole application.

## After: three independent services

```text
                    Independent REST APIs
       +----------------+  +----------------+  +----------------+
       | Student Service|  | Course Service |  |  Marks Service |
       |    :8081       |  |     :8082      |  |      :8083      |
       +-------+--------+  +-------+--------+  +--------+-------+
               |                   |                    |
       +-------v--------+  +-------v--------+  +--------v-------+
       | studentdb      |  | coursedb       |  | marksdb        |
       | (isolated)     |  | (isolated)     |  | (isolated)     |
       +----------------+  +----------------+  +----------------+
```

Each service owns its REST controller, business service, model, repository and database configuration. For this Day 08 lab, services are tested independently; service discovery and inter-service calls are not yet introduced.
