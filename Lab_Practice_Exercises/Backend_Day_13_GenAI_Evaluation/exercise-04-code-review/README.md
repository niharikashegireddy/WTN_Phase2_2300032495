# Exercise 4 — Review a Spring Boot service class using GenAI

The sample `StudentService.java` is intentionally minimal. Review it for correctness, error handling, validation boundaries, testability and maintainability.

## Review points students should investigate
1. `findById(id).get()` can throw `NoSuchElementException` when the ID does not exist. Consider a domain-specific not-found exception.
2. Decide how the controller should translate not-found conditions into HTTP 404.
3. Decide whether duplicate email and invalid fields should be validated before persistence or through constraints and exception handling.
4. Consider whether delete should check existence and what the API should return.
5. Add unit tests for create, get existing, get missing, list and delete.
6. Keep transaction boundaries and business rules in the service layer where appropriate.

## GenAI prompt
Act as a senior Java/Spring Boot reviewer. Review the supplied service class. Report only issues supported by the code or clearly label assumptions. For each issue, explain impact and priority, then suggest a minimal correction. Include JUnit 5 and Mockito test ideas. Do not rewrite unrelated code or invent repository methods that are not shown.

## Student task
Improve the class, implement a not-found path, and write tests. Compare the AI review with your own review and explain which suggestions you accepted or rejected.
