# Exercise 2 — Explain a Spring Boot exception and debug it

## Sample error
```text
org.springframework.beans.factory.NoSuchBeanDefinitionException:
No qualifying bean of type 'com.example.repository.StudentRepository' available
```

## What it generally means
Spring tried to inject a `StudentRepository` bean but could not find a bean of that type in the application context.

## Debugging checklist
1. Confirm `StudentRepository` is an interface extending `JpaRepository` or another Spring Data repository interface.
2. Check that the repository package is under the application's component-scan root.
3. Confirm Spring Data JPA is included in the module dependencies.
4. Check for incorrect package names or imports.
5. If the repository is in a separate module, confirm that module is on the classpath and repository scanning is configured.
6. Restart and inspect the full stack trace after fixing the first root cause.

## GenAI prompt
Explain this Spring Boot exception in beginner-friendly language. Identify the likely root causes, show how to verify each cause, and give a safe step-by-step debugging process. Separate facts visible in the stack trace from hypotheses. Do not claim a fix is certain without seeing the relevant project structure and configuration.

Paste the complete stack trace and relevant application/repository classes below this prompt.

## Student task
Create a different exception in your own application, capture the full stack trace, ask GenAI for help, and verify the proposed fix.
