# DecoUp Backend

Scaffolding only for a decor marketplace and decor/PC-assembly service bookings. One Spring Boot modular monolith now, with explicit seams for possible future extraction. Web/landing belongs in decoup-web; mobile planning belongs in decoup-mb. Specifications live in each repo's `.ai/knowledge/requirements/`; decoup-specs renders them.

## Layout

```text
.agents/skills/          AI Skill OS skills (pinned in .ai/lock.yaml) + project skills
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
.ai/                    AI Skill OS manifest, lock, knowledge index, guard hooks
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

Skills come from the AI Skill OS (`ai-skills` CLI): `.ai/manifest.yaml` says what this repo wants, `.ai/lock.yaml` pins exact versions and hashes, and the managed block at the end of [AGENTS.md](AGENTS.md) lists them. Project skills (`$decoup-be-to-spec`, `$decoup-be-to-ticket`, `$mono-to-microservices`, `handoff`) live beside them in `.agents/skills/` and are edited here. Check or restore the installed copies with `ai-skills verify` / `ai-skills sync`; see the [Agent Skills Guide](docs/AGENT_SKILLS_GUIDE.md).

Settings: [planning.json](docs/agents/planning.json), [issue-tracker.md](docs/agents/issue-tracker.md), [triage-labels.md](docs/agents/triage-labels.md), [domain.md](docs/agents/domain.md). AGENTS.md is canonical. Trello is disconnected; tickets stay as local drafts in `.scratch/trello/`. Read [architecture](docs/ARCHITECTURE.md) before adding code.

### Project-owned planning

Use `$decoup-be-to-spec` for feature specs (items in `.ai/knowledge/requirements/`), then `$decoup-be-to-ticket` for tickets (`.ai/knowledge/work/`). Planning settings: [planning.json](docs/agents/planning.json). See [the planning setup](docs/agents/project-planning.md) and [complete skill guide](docs/AGENT_SKILLS_GUIDE.md). Customize project skills here; AI Skill OS skills change only through `ai-skills update`.

## Contributing

See [Git hooks, commit conventions, CI and GitHub Flow](CONTRIBUTING.md).
