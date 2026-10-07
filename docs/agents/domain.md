# Domain docs

Use a single documentation context: `CONTEXT.md` at the repository root and `docs/adr/`. The domain packages are separate code/data ownership boundaries; one glossary does not merge those boundaries. No `CONTEXT-MAP.md` is needed today.

Before exploring domain code, read `CONTEXT.md` and ADRs relevant to the area. Use canonical terminology in tickets, tests and code. Surface conflicts with an ADR rather than silently overriding it.

`CONTEXT.md` is a glossary only. Product requirements belong in `.ai/knowledge/requirements/` (feature items; see issue-tracker.md); technical structure belongs in `docs/ARCHITECTURE.md`; consequential trade-offs belong in numbered ADRs.

Create further ADRs only when a consequential decision actually lands. Introduce a context map and per-context glossaries later only if terminology genuinely diverges. Coordinate shared product term changes with the sibling repository; do not silently copy over its decisions.

## Formats (AI Skill OS)

- `CONTEXT.md` entries: `**Term**:` on its own line, a one- or two-sentence definition, then `_Avoid_: <synonyms not to use>`.
  `ai-skills knowledge discover` indexes them into `.ai/knowledge/domain/glossary-index.md` (searchable with
  `ai-skills knowledge search`); `CONTEXT.md` stays the authority. The `domain-modeling` skill records settled terms here.
- ADRs: `docs/adr/NNNN-slug.md`, next free number. Offer one only when a decision is hard to reverse, surprising
  without context and the result of a real trade-off. New ADRs use the `architecture` skill format (title, `Status:`,
  Context, Decision, Alternatives, Consequences), kept short; existing ADRs stay as written. They are indexed into
  `.ai/knowledge/decisions/adr-index.md`.
