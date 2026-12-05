---
name: decoup-be-to-ticket
description: Breaks an approved DecoUp backend feature into small repo-owned tickets written as .ai/knowledge/work/ items, each mapped to its feature revision, user stories and acceptance criteria with blocking edges. Use when the user asks to ticket, slice or plan the work of an approved DU-BE spec, or to re-slice after a spec revision. Never publishes anywhere.
---

# DecoUp backend to ticket

## Purpose
Turn an approved feature into vertical, independently verifiable tickets for **this repo only**, using the Skill
OS `planning` skill ([tracer-bullet tickets](../planning/references/tickets.md)) and the ticket item format in
[spec-item.md](../requirements/references/spec-item.md). Trello is disconnected
(`docs/agents/planning.json` `trello.enabled: false`): tickets live in `.ai/knowledge/work/`.

## When to use
- "Ticket DU-BE-...", "break this spec into tickets", "what are the slices for ...".
- `ai-skills next` reports an approved feature without tickets, criteria in no ticket, or tickets cut from an
  older revision.

## When NOT to use
- The feature is a draft, superseded, or `approved_revision` differs from `revision`: back to
  `decoup-be-to-spec` (at most `state: blocked` discussion tickets).
- Work owned by another repo: link it as a prerequisite, do not ticket it here.
- Implementing a ticket: `tdd` / `implementation`.

## Procedure
1. **Context.** `ai-skills knowledge graph DU-BE-<slug>` shows the stories, criteria, existing tickets and code.
   Read the whole feature item, linked features and the code involved. Confirm `lifecycle: approved` and
   `approved_revision == revision`.
2. **Slice**: each ticket is a thin, complete, verifiable outcome across the layers this repo owns. Include the public module seams, contract changes and tests the slice needs; link client work as separate tickets in their repos.
   - Map every ticket to the feature, its revision, `US-XX` and `AC-XX` IDs. Every approved criterion is covered by
     at least one ticket; name blockers (`blocked_by`, "None" if it can start now); no cycles.
   - One story may need several tickets; do not create a ticket per story by default.
3. **Agree the breakdown.** Show the numbered list (title, outcome, ACs, blocked by) and get approval before
   writing files. Do not silently grow scope or close the spec.
4. **IDs.** Reconcile with existing items first. New tickets get stable IDs `DU-BE-<feature-slug>-T01`, `T02`...
   A revision, a title change or an external key never creates a new identity. A verified tracker key goes in
   `external_key`; never guess one.
5. **Write** `.ai/knowledge/work/<ticket-id>.md`: frontmatter `id`, `title`, `feature`, `feature_revision`,
   `stories`, `criteria`, `blocked_by`, `state` (`draft` until the breakdown is approved, then `ready`; `blocked`
   with the reason when a prerequisite is missing), `status: CONFIRMED`; body with Outcome, Acceptance checklist and
   Expected evidence. Re-sliced tickets keep their ID and move to the new `feature_revision`.
6. **Validate.** `ai-skills knowledge check`, then `ai-skills next` shows what is ready.
7. **Publishing** is out of scope while Trello is disconnected; turning `trello.enabled` on is not approval to
   publish. Tracker ids, once real, go under `tracker:`.

## Output
Table of tickets (ID, title, ACs covered, blocked by, state), the AC coverage check, uncovered or blocked items
with the reason, and the item paths written.
