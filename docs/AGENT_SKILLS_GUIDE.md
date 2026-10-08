# DecoUp Backend — Agent Skills Guide

Skills come from the AI Skill OS (`ai-skills` CLI) plus a few skills this repo owns. The list of installed skills
with one-line descriptions is generated into the managed block at the end of [AGENTS.md](../AGENTS.md); this guide
says where things are configured and how the pieces fit.

## Where things live

| What | Where |
| --- | --- |
| Canonical agent instructions | [AGENTS.md](../AGENTS.md) (the `ai-skills` block is regenerated; edit outside it) |
| Which OS skills this repo wants, check commands, spec paths | [.ai/manifest.yaml](../.ai/manifest.yaml) |
| Exact versions and content hashes | [.ai/lock.yaml](../.ai/lock.yaml) (written by `ai-skills`, do not edit) |
| Specs and tickets | `.ai/knowledge/requirements/`, `.ai/knowledge/work/` (read-only view: `../decoup-specs`) |
| Project knowledge index (glossary, ADRs, code graph) | `.ai/knowledge/` (`ai-skills knowledge discover` refreshes it) |
| Guards run at commit / delivery | `.ai/hooks/` (called from [.githooks/pre-commit](../.githooks/pre-commit)) |
| Specs, tickets, Trello (disconnected) | [docs/agents/planning.json](agents/planning.json), [issue-tracker.md](agents/issue-tracker.md) |
| Triage vocabulary | [docs/agents/triage-labels.md](agents/triage-labels.md) |
| Glossary and ADR formats | [docs/agents/domain.md](agents/domain.md), [CONTEXT.md](../CONTEXT.md), `docs/adr/` |
| Project skills (edited here) | `.agents/skills/<name>/`, listed in [local-skills.json](agents/local-skills.json) |
| Vendored third-party skills the OS does not manage | [external-skills-source.json](agents/external-skills-source.json) |
| Living migration evidence | [project-state.md](../.agents/skills/mono-to-microservices/references/project-state.md) |

## Flow

1. **Explore.** `brainstorm` compares options; `wayfinder` maps a large multi-session effort as decision tickets;
   `research` answers questions about libraries, APIs and vendors from primary sources.
2. **Spec.** `$decoup-be-to-spec` interviews through open decisions and writes the feature item in
   `.ai/knowledge/requirements/` (built on the OS `requirements` and `acceptance-criteria` skills).
3. **Approve** the exact revision, then **ticket**: `$decoup-be-to-ticket` writes ticket items in
   `.ai/knowledge/work/` (built on the OS `planning` skill). `ai-skills next` tells you which step is due.
4. **Build** one unblocked ticket on an explicit implementation request: `tdd` / `implementation`, then
   `verification` (evidence, NOT RUN when not run) and `code-review`; `delivery` only when asked to commit or ship.
5. **Around it:** `debugging` for failures, `triage` for raw incoming reports, `refactoring` / `architecture` when
   real friction appears, `domain-modeling` for terms (recorded in `CONTEXT.md`), `mono-to-microservices` at ticket
   closeout, `handoff` to pass a session to another agent, `resolving-merge-conflicts`, `wizard` for steps only a
   human can perform.

Installing a skill never authorizes implementation, commits, branches, pushes or remote changes; AGENTS.md rules win.

## Project and vendored skills

| Skill | Owner | Use |
| --- | --- | --- |
| `decoup-be-to-spec` | project | Canonical backend spec with stable IDs, revisions and approval. Manual. |
| `decoup-be-to-ticket` | project | Local draft tickets from an approved spec. Manual. |
| `mono-to-microservices` | project | Keeps migration readiness and `references/project-state.md` current. |
| `handoff` | vendored (Matt Pocock, MIT) | Compact the session into a handoff doc. Kept until the OS has `ai-skills context --handoff`. |

## Which skill now?

In the chat, type `$next-step` (start of a session, after each step, or when unsure): it reads the project state,
the skill map and the conversation, and answers with the stage you are in, the next skill, why, and a prompt to
paste. Its `references/ticket-flow.md` lists the gates for implementing a ticket. From a terminal:

```bash
ai-skills next                          # from the project state: what is due and which skill does it
ai-skills which "what you want to do"   # from your words: the installed skills that match
```

The decoup-specs reader's Skills tab shows the same map: situations, stages, flows and "usually next".

## Maintaining skills

```bash
ai-skills verify            # installed copies match .ai/lock.yaml
ai-skills update --check    # newer OS versions (read-only); apply only what the user approves
ai-skills sync              # restore exactly what the lock says (fresh clone)
ai-skills knowledge check   # stale knowledge, changed specs
```

Run them from this repository with the AI Skill OS CLI on PATH. Never edit an OS-managed skill in place:
change it in the Skill OS, or `ai-skills fork <name>` it into a project skill. `.agents/skills/` copies are
committed (portable mode), so Codex, cloud agents and teammates see the same skills without installing anything.

## What changed on 2026-10-07

The 21 vendored Matt Pocock skills, the Matt updater and (mobile) the vendored Expo copies were replaced by AI Skill
OS skills: grilling / grill-with-docs / to-spec → the to-spec skill on `requirements`; to-tickets → `planning`;
implement → `implementation`; diagnosing-bugs → `debugging`; codebase-design / improve-codebase-architecture →
`architecture` / `refactoring`; prototype → `brainstorm`; writing-for-agents → `skill-creator`; ask-matt → this
guide; setup/update-matt-pocock-skills → `ai-skills update`. `resolving-merge-conflicts`, `triage`, `wayfinder`,
`wizard` and the Expo skills are now imported into the Skill OS at the same upstream commits and installed from there.
