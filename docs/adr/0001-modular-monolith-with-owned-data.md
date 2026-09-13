# Modular monolith with module-owned data

Start with one Spring Boot deployable and domain-oriented, closed Spring Modulith packages instead of microservices. This avoids network/operational complexity before product demand exists while retaining explicit public contracts and private implementations. Each module owns its future data; peers use agreed interfaces rather than foreign repositories or entities.

The trade-off is that tests and review enforce boundaries inside one process, and later extraction still requires explicit transport, data migration, consistency and failure-handling work. Empty module metadata is not a commitment to a database schema or one service per module.
