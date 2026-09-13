# Backend architecture

## Today

One Maven project, one Spring Boot application and one executable JAR. Java 21 target, Spring Boot 4.1.1 and Spring Modulith 2.1.1 (the compatible pair advertised by Spring Initializr at scaffold time). Only module metadata, a bootstrap entrypoint and architecture tests exist. There is no web starter, endpoint, database, schema, entity, repository, business service, queue or provider integration.

`com.decoup` contains the bootstrap. Its ten direct subpackages are application modules, listed in `src/README.md`. Each has `api/` (named public interface) and `internal/` (implementation-private). Each `@ApplicationModule(allowedDependencies = {})` starts with an explicit empty allowlist.

## Dependency rules

1. Default to zero module-to-module dependencies until a use case establishes a real need.
2. For an approved dependency, expose a small contract in the provider's `api` and allow only `provider :: api` on the consumer. No concrete contract or event is invented today.
3. Never import another module's internal classes, repositories or entities. Keep root-package module types to metadata; Spring Modulith also regards root-package types as public.
4. Keep the graph acyclic. Do not create a shared domain/common module as an escape hatch.
5. Keep module-specific configuration and adapters inside the owning module. Root code should not become a backdoor for cross-domain orchestration.
6. Run `./mvnw verify`. The tests assert that all ten modules are discovered (avoiding a silently empty verification) and call `ApplicationModules.verify()` for cycles, internal access and allowlists.

Package folders are not independently deployed services or Maven child projects. Java package visibility alone does not prevent every illegal cross-package access; Modulith tests are the executable guard.

## Data and interactions when implementation starts

Each module owns its future data and writes. A single PostgreSQL deployment is a possible starting point, not provisioned or modeled here. No cross-module ORM associations, direct joins/writes into another owner's tables, or shared entities. Use IDs and explicit read projections/contracts rather than repository injection across modules.

Choose synchronous in-process calls or internal events per actual need. Do not pretend an in-memory event is a durable cross-service guarantee. If a workflow must survive crashes, explicitly plan transaction boundaries, durable publication/outbox, delivery guarantees, idempotency, retry and reconciliation. Nothing in this scaffold implements those mechanisms.

Order coordinates marketplace purchases; booking represents services. Neither is payment or shipment ownership. Exact reservations, inventory, cancellation, refund and scheduling policies remain open product questions, not scaffold defaults.

## Extraction checklist (future, not a promise of effortless migration)

Extract only for demonstrated independent scaling, deployment cadence, reliability or team ownership. A good package boundary reduces code coupling but does not eliminate distributed-systems work.

For the selected module: inventory inbound/outbound contracts and data ownership; eliminate cross-owner transactions; version transport contracts/events; plan data movement and compatibility; add auth, observability, timeouts, retries, idempotency and failure/reconciliation behavior; replace selected in-process dependencies with explicit transport adapters; migrate incrementally with a rollback/cutover plan. Retain monolithic deployment until these costs are justified.

Chat, notifications, search or media might eventually be candidates; none is mandated to be first. No service registry, gateway, Kafka, Kubernetes, shared database schema or deployment scaffolding is prebuilt.

FE communicates through a future external backend contract, not these Java package types. Keep that client contract stable while internal modules move. A BFF is deferred unless client-specific needs warrant it.

Primary references: [Spring Modulith module model](https://docs.spring.io/spring-modulith/reference/fundamentals.html), [structural verification](https://docs.spring.io/spring-modulith/reference/verification.html), [Spring Initializr](https://start.spring.io).
