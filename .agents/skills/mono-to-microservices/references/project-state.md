# Living migration reference — DecoUp backend

Last verified scope: initial scaffold inspected on 2026-09-06. No feature implementation or service extraction is present. This is a bounded evidence index, not the product specification or a second architecture document.

## Standing decisions

- [Architecture](../../../../docs/ARCHITECTURE.md) and [ADR-0001](../../../../docs/adr/0001-modular-monolith-with-owned-data.md) are authoritative for architectural decisions.
- One Spring Boot deployable, closed modules, explicit named API allowances and future module-owned data.
- The counterpart repo is `../decoup-web` relative to this repository root; coordinate via linked tickets. Its current state must be inspected separately before making cross-repo claims.

## Observed boundary inventory

| Area | Observed facts / evidence | Extraction or compatibility status |
| --- | --- | --- |
| Domain ownership | Ten placeholders: identity, marketplace, order, booking, payment, shipping, chat, notification, media, search. [Domain inventory](../../../../src/README.md). | Scaffold only; no extraction candidate selected. |
| In-process contracts | Each domain declares named api and empty allowedDependencies in package-info.java; no contract types or business methods. | No real interaction graph or transaction behavior to extract. |
| Data / events | No database schema, repository, transaction, event publication or message broker. | Data migration, delivery guarantees and compensation are unknown/not designed. |
| Structural guard | [ModularityTests](../../../../src/test/java/com/decoup/ModularityTests.java); `./mvnw verify`. | Prior scaffold validation passed; this does not establish distributed runtime guarantees. |
| Client / provider contracts | No HTTP endpoints or third-party integration. | No versioning, consumer or provider compatibility evidence yet. |

## Open gates

No measured extraction motivation, rollout design, operational owner, failure-recovery evidence or accepted migration plan exists. Stay monolithic. These absences are expected at scaffold stage, not tickets to build unnecessary infrastructure now.

As features land, expand only affected rows to record actual owners, contracts, dependencies, transaction boundaries and coupling, with source/ticket/ADR links and a per-entry verification date. Record remaining uncertainty rather than inferring behavior from folder names.

## Maintenance log

- 2026-09-07: Verified repository renames to decoup-be, decoup-web and decoup-mb. The mobile counterpart now has a React Native + Expo + TypeScript bootstrap, not product behavior. Canonical specs remain in decoup-specs; skill names and scope IDs are unchanged. No API contract or extraction decision changed.

- 2026-09-06: Added independent mobile planning and canonical sibling decoup-specs repository. Planning uses repo-specific spec/ticket adapters; Trello remains disabled. Product module boundaries and runtime contracts are unchanged. See docs/agents/planning.json relative to the code repo root.

- 2026-09-06: Created the custom skill and this initial state from the inspected scaffold. No product code changed. Future implementation sessions maintain this reference; enduring checklist changes require a recorded reason.
