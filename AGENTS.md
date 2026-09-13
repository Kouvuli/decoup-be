# DecoUp backend

This repository is BE-only: one Spring Boot modular monolith. Read `docs/ARCHITECTURE.md` before structural changes and `CONTEXT.md` for domain terms.

## Scope and safeguards

- The initial deliverable is scaffolding only. Implement features only on a later explicit request.
- Keep web UI/Next.js in decoup-web and native/mobile code in decoup-mb. Cross-repo work needs separate linked tickets, not a wider interpretation of a skill.
- Commit, create branches, push, provision services and change remote trackers only when explicitly requested. An installed skill is not authorization.
- `AGENTS.md` is canonical, including when running setup. Edit it rather than creating or preferring `CLAUDE.md`.
- When a skill names a generic Skill tool, read the installed `.agents/skills/<name>/SKILL.md` and required references using the available host tools. User-only skills remain explicit entry points.
- Upstream auto-commit/branch instructions in implement, prototype, wayfinder, wizard and merge-conflict flows are subordinate to these safeguards. Without authorization, retain local evidence and report the next Git action.
- If subagents are unavailable, report that limitation and use sequential research or separately labeled review passes; do not claim independent parallel review.
- Before work involving skill behavior, read `docs/agents/skill-workflow.md`. Configuration changes belong in `docs/agents/`, skill instruction changes in `.agents/skills/`.

## Boundaries

- Domains live directly under `com.decoup`; keep only bootstrap code at the root.
- Each domain has a named `api` interface and private `internal` package. Root package types are public to Modulith, so keep domain implementations out of that root.
- Modules start with zero allowed inter-module dependencies. Add a reviewed `domain :: api` allowance when an actual use case needs it.
- Each module owns its future data; never share repositories, entities, tables or cross-module writes. No schemas exist yet.
- Run `./mvnw verify` for compilation, module discovery and dependency verification. Test behavioral seams only after they are agreed.

## Agent skills

### Living migration guidance

For implementation, refactoring or contract work, read `.agents/skills/mono-to-microservices/SKILL.md` before changing affected boundaries. At ticket closeout, assess migration impact; refresh its `references/project-state.md` when facts change, and update the skill's durable guidance when an agreed architectural decision changes it. Report no-impact changes without unnecessary document churn. This is task-time maintenance, not a background watcher.

### Skill updates

For upstream skill refresh/discovery requests, use `.agents/skills/update-matt-pocock-skills/SKILL.md`. Audit first and apply only the specifically approved set. `docs/agents/local-skills.json` identifies project-owned skills; upstream updates must preserve them and their living references.

### Issue tracker

Use `decoup-be-to-spec` and `decoup-be-to-ticket` for DecoUp planning. Read `docs/agents/planning.json` and `docs/agents/issue-tracker.md`. Canonical specs live in the configured sibling decoup-specs checkout; these workflows may write this repo's scoped specs there after reading its AGENTS.md. Cross-scope changes require explicit scope approval. Discovery stays in .scratch; Trello drafts/sync records live in .scratch/trello. Trello is intended but disabled until MCP, verified destination IDs and publication approval exist.

Delivery hierarchy is Epic → Feature → User Story → Acceptance Criterion → repo-owned ticket. Trello cards are tickets, not copies of Epics or Stories; preserve verified `DE-` keys separately from stable local draft IDs.

Preserve these custom routing/configuration choices when running setup or updating upstream. Explicit upstream to-spec/to-tickets requests must follow central-source and publication safeguards; recommend the project-owned adaptation rather than silently launching a different user-only skill. Never create a second canonical local spec.

### Triage labels

Use the five default state roles plus bug/enhancement categories. Read `docs/agents/triage-labels.md` before triage.

### Domain docs

Single-context documentation: root `CONTEXT.md` and `docs/adr/`. Read `docs/agents/domain.md` before consuming or changing domain documentation.
