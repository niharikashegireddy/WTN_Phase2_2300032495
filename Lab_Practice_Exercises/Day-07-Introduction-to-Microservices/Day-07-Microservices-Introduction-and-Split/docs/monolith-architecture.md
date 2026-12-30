# Monolithic architecture

```text
              Client / Postman
                     |
              Spring Boot App
                     |
      +--------------+--------------+
      |              |              |
 Student Module  Course Module  Marks Module
      |              |              |
      +--------- Department Module--+
                     |
             Shared application
                     |
             student_monolith_db
```

All four modules are deployed as one application. They share one process and one database schema. A module can call another module's service directly inside the application.
