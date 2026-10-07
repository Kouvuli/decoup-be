---
name: decoup-be-to-spec
description: Writes or revises a DecoUp backend feature spec (or epic) as a requirement item in this repo's .ai/knowledge/requirements/, interviewing through unresolved decisions first and keeping stable DU-BE IDs, revisions and approval history. Use when the user asks to spec, re-spec, approve or update a DecoUp backend feature. Writes specs only, never code or tickets.
---

# DecoUp backend to spec

## Purpose
Turn an agreed backend change into a feature item `.ai/knowledge/requirements/DU-BE-<slug>.md` in THIS repo,
using the Skill OS `requirements` and `acceptance-criteria` skills (item format:
[spec-item.md](../requirements/references/spec-item.md)). The repo's knowledge is the source of truth; the
decoup-specs reader only displays it.

## When to use
- "Spec this", "write the spec for ...", "update DU-BE-... for ...", "approve revision N of ...".
- A ticket or code change shows the approved spec is wrong or incomplete (a mismatch is a finding: propose a
  requirement change, never approve whatever the code does).

## When NOT to use
- Vague idea, no agreed direction yet: `brainstorm` (or `wayfinder` for a multi-session effort).
- Breaking an approved spec into work: `decoup-be-to-ticket`.
- A shared `DU-SH-*` contract or the epic owned by another repo (`kind: reference` here, `owner:` says where):
  edit it in the owner repo only when the user asks for that cross-scope work.
- Implementation, commits, pushes.

## Procedure
1. **Context.** `ai-skills knowledge search <terms>` and `ai-skills knowledge graph DU-...` find the related
   features, criteria, tickets and code. Read `AGENTS.md`, `CONTEXT.md` and relevant ADRs.
2. **Find the target.** Revise the existing item rather than creating a sibling; ask when several fit. Create an
   epic (`kind: epic`, owned by decoup-be) only when the user asked for that grouping, and never hide several
   independently deliverable features in one item.
3. **Interview** only for decisions that block an accurate spec, following `requirements`
   ([interview rounds](../requirements/references/interview.md)): ask the current frontier in numbered rounds,
   each question with why it matters, the options and one marked recommendation; look facts up in code, ADRs,
   `CONTEXT.md` and research instead of asking. Keep an answer ledger in the conversation; a recommendation is not
   a decision; deferred questions stay open with what they block.
4. **Write one consolidated revision**:
   - Scope: backend behaviour, module ownership (Spring Modulith `api`/`internal` seams) and agreed contracts; UI and native behaviour stay in the client repos' features.
   - Stories `### US-01 — ...`; criteria `- AC-01 (US-01): Given ..., when ..., then ...`, each testable. Never
     renumber an approved criterion.
   - Sections required by `.ai/manifest.yaml` `requirements.required_sections` (Problem, Scope, User Stories,
     Decisions and Contracts, HLD, LLD, Acceptance Criteria, Verification, Dependencies, Out of Scope, Open
     Questions, Revision History; Assumptions, Data Modelling and Non-functional when they apply).
   - Any content change bumps `revision`, sets `lifecycle: draft` and clears `approved_revision` /
     `approval_evidence`, keeping the old approval in Revision History.
   - Settled domain terms go to `CONTEXT.md`; propose an ADR only by the `domain-modeling` criteria.
5. **Approval** only when the user approves this exact revision and its verification seams: set
   `lifecycle: approved`, `approved_revision: <revision>`, `approval_evidence: "<who, when, where>"`. Epic approval
   never approves child features.
6. **Changed an approved spec?** `ai-skills next` lists the tickets cut from the old revision; say they need
   re-slicing with `decoup-be-to-ticket`. Other repos holding a copy see it through `ai-skills knowledge check`
   (`adopt --refresh-references` re-syncs them).
7. **Validate.** `ai-skills knowledge check` (IDs, story/criterion mapping, approval rules) and
   `ai-skills knowledge discover` (graph). In `../decoup-specs`, `npm run catalog` refreshes the reader.

## Output
Item path, feature ID, revision and lifecycle, story IDs, what changed, open or deferred questions, and the
`knowledge check` result (or NOT RUN, with why). When a revision is approved, suggest `$decoup-be-to-ticket`;
do not run it.
