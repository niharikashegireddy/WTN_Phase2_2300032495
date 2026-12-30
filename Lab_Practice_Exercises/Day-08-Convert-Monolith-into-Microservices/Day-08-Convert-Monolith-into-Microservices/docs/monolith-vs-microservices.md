# Monolithic vs Microservices

| Aspect | Monolith | Microservices |
|---|---|---|
| Deployment | One application | Services deploy independently |
| Codebase | Usually one codebase | Separate service projects/codebases |
| Data | Often shared database | Each service owns its data |
| Scaling | Scale whole application | Scale a selected service |
| Failure impact | Can affect the whole application | Can be isolated, depending on design |
| Complexity | Simpler to start | More operational complexity |
| Communication | In-process method calls | Usually network APIs or messaging |

## Explanation for evaluation
A monolith packages Student, Course and Marks modules in one deployable application. In the microservices approach, these capabilities are split into independently deployable Spring Boot services. Each service has its own REST endpoints and data store. This improves independent deployment and scaling, but introduces network, monitoring, security and data-consistency concerns.
