# Day 5 – Spring Testing and Mocking

## Learning goals
- Write JUnit 5 unit tests for `StudentService`.
- Use Mockito `@Mock`, `@InjectMocks`, `when()`, `thenReturn()` and `verify()`.
- Test REST endpoints with Spring MockMvc.

## Run tests
Requires Java 17+ and Maven. From this folder run:
```bash
mvn test
```
Run the app with `mvn spring-boot:run`; API base path: `/api/students`.

## Test coverage
`StudentServiceTest` covers student creation, retrieval, not-found behavior and deletion.
`StudentControllerTest` uses `@WebMvcTest` and MockMvc to test POST and GET endpoints.

## Notes
This exercise uses an in-memory repository so tests are repeatable and do not need MySQL.
The service throws `IllegalArgumentException` when a student does not exist.
