# Skill workflow notes

How skills behave in this repository. Configuration is in `docs/agents/`; OS skill content is changed only in the
AI Skill OS; project skills are edited in `.agents/skills/`.

- **Hosts.** Codex and other Agent Skills hosts discover `.agents/skills/` directly. If a host has no generic Skill
  tool, read the skill's `SKILL.md` and the references it links. `$name` invokes a skill in Codex.
- **Invocation.** Project skills keep `agents/openai.yaml` with `allow_implicit_invocation: false` for the manual
  spec/ticket entry points; OS skills are model-invoked when their description matches.
- **Scope.** A vertical ticket covers the layers **this repository owns**. Link a companion ticket for another repo
  and agree the contract; a skill's schema/API/UI example is not authorization to cross repo scope.
- **Git.** Commit, branch and push steps inside skills (`delivery`, `finish-branch`, `wayfinder`, `wizard`,
  `resolving-merge-conflicts`) need explicit authorization from the user; without it, keep local evidence and report
  the next Git action.
- **Subagents.** `code-review`, `research` and `subagent-development` may delegate. If the host has no subagents,
  say so and run sequential, separately labelled passes.
- **Prototypes and research.** Throwaway prototypes (the `brainstorm` skill's prototype reference) stay in a temp
  workspace, never in production source. Research notes go in `docs/research/`.
- **Wizard.** Generated wizard scripts are reviewed before a human runs them; never store real secrets in tracked files.
- **Knowledge.** `ai-skills knowledge discover` re-indexes `CONTEXT.md`, ADRs and the sibling specs into
  `.ai/knowledge/`; `knowledge-update` keeps it true after a change.
- **CLAUDE.md.** AGENTS.md is canonical. Only the `agents` adapter is enabled; add the `claude` adapter
  (`ai-skills init --adapter agents,claude`) only if the team decides to.

History before 2026-10-07 (Matt Pocock setup, Trello publication flow) is in git history.
