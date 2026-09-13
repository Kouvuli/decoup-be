# DecoUp Backend

Scaffolding only for a decor marketplace and decor/PC-assembly service bookings. One Spring Boot modular monolith now, with explicit seams for possible future extraction. Web/landing belongs in decoup-web; mobile planning belongs in decoup-mb. Canonical specifications live in decoup-specs.

## Layout

```text
.agents/skills/          25 skills: 21 Matt Pocock + 4 project-owned
.mvn/wrapper/           pinned Maven distribution
.scratch/               discovery / unpublished Trello drafts
src/main/java/com/decoup/
  DecoUpApplication.java
  identity/ marketplace/ order/ booking/ payment/
  shipping/ chat/ notification/ media/ search/
src/main/resources/     application name only
src/test/java/com/decoup/
  ModularityTests.java
docs/                   architecture, ADR, agent configuration and guide
AGENTS.md               canonical agent instructions
CONTEXT.md              product glossary
pom.xml                 single application, not a multi-service build
```

Each domain has module metadata, a named `api/` and private `internal/`. No business logic, controllers, fake API, data model, provider or database exists.

## Verify

Use a JDK 21+ supported by the selected Spring Boot release; the project compiles to Java 21. Maven is supplied by the wrapper (first run requires network).

```sh
./mvnw verify
```

On Windows use `mvnw.cmd verify`. Tests verify discovery of all ten domains and their dependency rules; no product behavior is tested. The bootstrap deliberately has no HTTP server or endpoints.

## Agent skills

Four project-owned skills extend the upstream set. The planning adapters below join the original two: `$mono-to-microservices` maintains migration guidance during implementation; `$update-matt-pocock-skills` audits upstream changes and useful new skills before approved updates. Both are documented in the guide below; neither runs on a background schedule.

Read [the complete Agent Skills Guide](docs/AGENT_SKILLS_GUIDE.md) for every installed skill, invocation type, dependencies, exact read/edit paths and workflow. **To change settings:** edit [docs/agents/issue-tracker.md](docs/agents/issue-tracker.md), [triage-labels.md](docs/agents/triage-labels.md) or [domain.md](docs/agents/domain.md). AGENTS.md is canonical.

Setup preserves local discovery and uses central Markdown specs; Trello is intended but disconnected. Open a task in this repo and begin with `$ask-matt` or `$grill-with-docs`. No remote or commits were created. Read [architecture](docs/ARCHITECTURE.md) before adding code.

### Project-owned planning

Use `$decoup-be-to-spec` for canonical specs in `../decoup-specs/specs/backend/`, then `$decoup-be-to-ticket` for reviewed drafts and later Trello publication. Configure the sibling path and future verified board/list IDs in [planning.json](docs/agents/planning.json). See [the planning setup](docs/agents/project-planning.md) and [complete skill guide](docs/AGENT_SKILLS_GUIDE.md). Originals stay untouched; customize only namespaced project-owned skills.

## Contributing

See [Git hooks, commit conventions, CI and GitHub Flow](CONTRIBUTING.md).
