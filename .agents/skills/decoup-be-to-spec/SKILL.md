---
name: decoup-be-to-spec
description: Writes or revises a DecoUp backend feature spec (or its epic) in the shared decoup-specs repo, interviewing through unresolved decisions first and keeping stable DU-BE IDs, revisions and approval history. Use when the user asks to spec, re-spec, approve or update a DecoUp backend feature. Writes specs only, never code or tickets.
---

# DecoUp backend to spec

## Purpose
Turn an agreed backend change into a canonical Feature spec in `../decoup-specs/specs/backend/DU-BE-<slug>.md`, built on
the Skill OS `requirements` and `acceptance-criteria` skills and shaped by decoup-specs' own template and approval
rules. The spec repo is the single source of requirements; this repo never keeps a second copy.

## When to use
- "Spec this", "write the spec for ...", "update DU-BE-... for ...", "approve revision N of ...".
- A ticket or code change shows the approved spec is wrong or incomplete (a mismatch is a finding: propose a
  requirement change, never approve whatever the code does).

## When NOT to use
- Vague idea, no agreed direction yet: `brainstorm` first.
- Breaking an approved spec into work: `decoup-be-to-ticket`.
- Shared or another surface's spec without the user asking for that cross-scope work: ask first.
- Implementation, commits, pushes: not part of this skill.

## Procedure
1. **Sources.** Read this repo's `AGENTS.md` and `docs/agents/planning.json` (`specRepository`, `specDirectory`).
   The same spec paths are in `.ai/manifest.yaml` `requirements.paths`; `ai-skills knowledge search <terms>` finds
   specs by ID, title or text. Then read decoup-specs' `AGENTS.md`, `docs/authoring.md`, `docs/workflow.md` and
   `templates/spec.md` (or `templates/epic.md`). If the spec checkout is missing or ambiguous, ask and stop writing;
   never fall back to a spec under `.scratch/`.
2. **Find the target.** Search existing Epics and Features by ID, title, domain and scope. Revise the intended file
   instead of creating a sibling; ask when several fit. Create an Epic only when the user asked for that grouping,
   and never hide several independently deliverable Features in one spec.
3. **Interview** only for decisions that block an accurate spec, following `requirements`
   ([interview rounds](../requirements/references/interview.md)): ask the current frontier in numbered rounds,
   each question with why it matters, the options and one marked recommendation; look facts up in code, ADRs,
   `CONTEXT.md` and research instead of asking. Keep an answer ledger in the conversation and do not edit the spec
   after every round. A recommendation is not a decision. Deferred questions stay open with what they block.
4. **Write one consolidated revision** per changed document:
   - Scope: backend behaviour, module ownership (Spring Modulith `api`/`internal` seams) and agreed contracts; UI and native behaviour stay in linked client specs.
   - Every User Story gets a stable `US-XX`; every criterion is `AC-XX (US-XX)` written Given/When/Then
     (`acceptance-criteria`), each one testable.
   - Fill the template sections (Problem, Scope, Assumptions, User Stories, Decisions and Contracts, HLD, LLD,
     Data Modelling when needed, Acceptance Criteria, Non-functional, Verification, Dependencies, Out of Scope,
     Open Questions, Revision History). Link ADRs, contracts and related specs; do not copy them. Unknown or future
     dependencies stay Open Questions, never invented IDs.
   - Hash the file before you start and re-check right before writing; stop and reconcile a concurrent change.
   - Keep ID and path. Any content change bumps `revision`, sets `status: draft` and clears approval
     (`approved_revision`, `approval_evidence`), keeping the old approval in Revision History.
   - Settled domain terms go to `CONTEXT.md`; propose an ADR only by the `domain-modeling` criteria.
5. **Approval** happens only when the user approves this exact revision and its verification seams; record the
   evidence they gave. Epic approval never approves child Features.
6. **Changed an approved spec?** List the affected local tickets (`.scratch/trello/*/sync.json` with this
   `specId`) and say they need reconciliation. Do not edit tickets or other repos here.
7. **Validate.** Run `npm run catalog` in `../decoup-specs`. If it fails or cannot run, fix the draft or report it
   as unvalidated; the previous HTML catalog proves nothing.

## Output
Canonical path, Epic ID, Feature ID, revision and status, Story IDs, what changed, open or deferred questions and
whether `npm run catalog` passed (or NOT RUN, with why). When a revision is approved, suggest
`$decoup-be-to-ticket`; do not run it.
