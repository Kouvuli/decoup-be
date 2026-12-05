# backend specifications and tickets

`$decoup-be-to-spec` writes feature items into `.ai/knowledge/requirements/` and `$decoup-be-to-ticket` writes
ticket items into `.ai/knowledge/work/`, both in this repo. They are user-invoked project skills built on the AI
Skill OS `requirements`, `acceptance-criteria` and `planning` skills; see [issue-tracker.md](issue-tracker.md).

Spec creation writes a draft; approval of an exact revision is a separate, explicit decision recorded in the item
(`approved_revision`, `approval_evidence`). Any later change bumps the revision and returns it to draft.

Shared contracts (`DU-SH-*`) and the epic are owned by one repo (decoup-be; the brand visual language by
decoup-web). Other repos hold pinned copies that `ai-skills knowledge check` flags when the owner moves.

The decoup-specs repo renders all three repos' items as a read-only site and keeps the workspace guides.

## Later Trello setup

Trello is disconnected. If it is reconnected: verify the real board/list, fill `planning.json`, then publish only
an approved set; keep card ids under each ticket's `tracker:` and the card key in `external_key`.
