# Planning: specs and tickets in this repo's knowledge

Specs and tickets are AI Skill OS knowledge items in this repo, not files in another repo or a tracker:

| What | Where | Written by |
| --- | --- | --- |
| Feature specs (and the epic, owned by decoup-be) | `.ai/knowledge/requirements/DU-BE-<slug>.md` | `$decoup-be-to-spec` |
| Shared contracts owned elsewhere | same folder, `kind: reference` (pinned copy; `owner:` says which repo) | the owner repo; `ai-skills adopt --refresh-references` re-syncs |
| Tickets | `.ai/knowledge/work/DU-BE-<slug>-T01.md` | `$decoup-be-to-ticket` |
| Discovery maps / decision tickets | `.scratch/<effort>/` (local), or `work/` items with `kind: decision` | `wayfinder` |

Format and rules: the `requirements` skill's `references/spec-item.md`. `ai-skills knowledge check` validates them;
`ai-skills next` says what is ready, stale or missing; `ai-skills knowledge graph DU-BE-<slug>` shows stories,
criteria, tickets and the code/tests that name them. The decoup-specs reader is a read-only view
(`npm run catalog` there).

Hierarchy: Epic → Feature → User Story → Acceptance Criterion → repo-owned ticket. One story may need tickets in
several repos; each repo tickets only what it owns and links the others as blockers.

Ticket state (`draft | blocked | ready | in-progress | done`) is execution state. Only an approved feature at its
current revision and an approved breakdown make a ticket `ready`. Record acceptance evidence before `done`.

Trello is disconnected (`planning.json` `trello.enabled: false`). Earlier card ids are kept under `tracker:` in
the adopted tickets; verified `DE-`/`DU-` keys stay in `external_key` and are never guessed.

## Wayfinding operations

- Map: `.scratch/<effort>/map.md` with Destination, Notes, Decisions so far, Not yet specified and Out of scope.
- Decision ticket: `.scratch/<effort>/issues/NN-<slug>.md`; `Status: open|claimed|resolved`, `Blocked by:` and a
  question. `ai-skills adopt` converts them into `work/` items (`kind: decision`) when you want them tracked.
- Frontier: open, unclaimed tickets whose blockers are all resolved; lowest number first.
