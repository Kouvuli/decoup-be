---
name: java-spring
description: Engineering conventions for Java and Spring Boot services - project layout, dependency injection, REST controllers, validation, transactions, JPA/data access, configuration, error handling, and testing with JUnit and Testcontainers. Use when working in a Spring Boot codebase (pom.xml or build.gradle with spring-boot dependencies).
license: MIT
---

# Java / Spring Boot

Applies on top of the core skills. Always follow the conventions already present in the project over these defaults.

## Orientation (do first)
- Identify Java and Spring Boot versions from `pom.xml` / `build.gradle`; do not use APIs newer than the project's versions (e.g. `jakarta.*` vs `javax.*` depends on Boot 3 vs 2).
- Find the layering in use (controller -> service -> repository, or hexagonal/ports) and package-by-feature vs package-by-layer, and follow it.
- Check `application*.yml|properties` and profiles before adding configuration.

## Conventions
- **Dependency injection**: constructor injection with `final` fields; no field `@Autowired`.
- **Controllers**: thin; map HTTP to service calls. Request/response DTOs (records are fine), never expose JPA entities directly. Validate input with `@Valid` + Bean Validation annotations.
- **Errors**: one `@RestControllerAdvice` translating domain exceptions to HTTP status + a consistent error body (RFC 7807 `ProblemDetail` on Boot 3). Do not leak stack traces.
- **Transactions**: `@Transactional` on service methods that need atomicity, not on controllers; `readOnly = true` for queries. Remember self-invocation bypasses the proxy.
- **Data access**: Spring Data repositories; derived queries or `@Query` with parameters (never string concatenation). Watch N+1 (use fetch joins / entity graphs) and pagination for list endpoints. Schema changes go through the project's migration tool (Flyway/Liquibase), never `ddl-auto=update` in shared environments.
- **Configuration**: typed `@ConfigurationProperties` over scattered `@Value`; secrets from environment/secret store.
- **Logging**: SLF4J with parameters (`log.info("x={}", x)`), no personal data or secrets.

## Testing
- Unit: plain JUnit 5 + Mockito for services; no Spring context.
- Slices: `@WebMvcTest` for controllers, `@DataJpaTest` for repositories.
- Integration: `@SpringBootTest` with Testcontainers for real databases/brokers when the project uses them.
- Run with the project's wrapper: `./mvnw test` or `./gradlew test`.

## Failure modes
- Mixing `javax` and `jakarta` imports.
- Lazy-loading exceptions from returning entities outside the transaction.
- Business logic in controllers or entities' getters.
