---
name: decoup-be-to-ticket
description: Breaks an approved DecoUp backend spec into small repo-owned tickets saved as local drafts under .scratch/trello/, each mapped to its epic, spec revision, user stories and acceptance criteria with blocking edges. Use when the user asks to ticket, slice or plan the work of an approved DU-BE spec. Never publishes anywhere.
---

# DecoUp backend to ticket

## Purpose
Turn an approved Feature spec into vertical, independently verifiable tickets for **this repo only**, using the
Skill OS `planning` skill ([tracer-bullet tickets](../planning/references/tickets.md)) and DecoUp's identity rules.
Tickets are local drafts: Trello is not connected (`docs/agents/planning.json` `trello.enabled: false`).

## When to use
- "Ticket DU-BE-...", "break this spec into tickets", "what are the slices for ...".
- Re-slicing after a spec revision (reconcile existing drafts, do not duplicate them).

## When NOT to use
- The spec is a draft, superseded or not approved at its current revision: write **blocked** discussion drafts at
  most, or go back to `decoup-be-to-spec`.
- Work owned by another repo: link it as a prerequisite, do not ticket it here.
- Implementing a ticket: `implementation` / `tdd`.

## Procedure
1. **Context.** Read `AGENTS.md`, `docs/agents/planning.json`, then in `../decoup-specs`: `AGENTS.md`,
   `docs/workflow.md`, `docs/authoring.md`. Read the whole canonical spec, linked specs and the code involved; a
   title or rendered excerpt is not enough. Confirm scope, status `approved` and that `approved_revision` equals
   `revision`.
2. **Slice** (planning tickets reference): each ticket is a thin, complete, verifiable outcome across the layers
   this repo owns. Include the public module seams, contract changes and tests the slice needs; link client work as separate tickets.
   - Map every ticket to Epic ID, Feature ID and revision, `US-XX` and `AC-XX` IDs. Every in-scope AC is covered by
     at least one ticket; name blockers ("None" if it can start now); check for cycles.
   - One Story may need several tickets; do not create a ticket per Story by default.
3. **Agree the breakdown.** Show the numbered list (title, outcome, ACs, blocked by) and get approval before
   writing files. Do not silently grow scope or close the spec.
4. **IDs.** Reconcile with existing drafts first. New tickets get stable local IDs `DU-BE-<spec-slug>-T01`, `T02`...
   A revision, a title change or an external key never creates a new local identity. Keep any verified external
   key (e.g. `DE-09901`) in `externalKey`; never guess one.
5. **Write drafts** to `.scratch/trello/<local-ticket-id>/`:
   - `draft.md`: local ID, external key if verified, scope/surface, Epic ID, Feature ID and revision, Story IDs,
     spec path, outcome, AC checklist, blockers, the evidence that will prove it done.
   - `sync.json`: `localTicketId`, `externalKey`, `epicId`, `specId`, `specRevision`, `storyIds`, `acceptanceIds`,
     `state` (`draft` or `blocked`), and `boardId`/`listId`/`cardId`/`cardUrl`/`lastSyncedAt` as `null`.
   - No credentials in files.
6. **Publishing** is out of scope while Trello is disconnected. If the user reconnects it later, follow
   `../decoup-specs/docs/trello.md`; turning `trello.enabled` on is not approval to publish.

## Output
Table of tickets (local ID, title, ACs covered, blocked by, state), the AC coverage check, uncovered or blocked
items with the reason, and the draft paths written. Requirements stay canonical in decoup-specs; drafts hold
execution summaries and links only.
