---
name: mono-to-microservices
description: Maintain DecoUp's migration readiness during implementation, review module or contract changes, and plan incremental extraction when explicitly requested. Refresh this skill's repo-specific state as boundaries evolve; do not turn ordinary feature work into a microservices migration. Use when implementing, reviewing or refactoring code that touches module boundaries or contracts, or when asked to refresh migration state or plan an extraction.
---

# Monolith to microservices

Keep the monolith easy to change today and preserve evidence for a future extraction decision. A clean package is not proof that a distributed service is needed or ready.

## Orient

Read root `AGENTS.md`, `docs/ARCHITECTURE.md`, relevant ADRs and the approved task/spec. Load [project-state.md](references/project-state.md) for this repository's current seams, blockers and evidence; verify affected entries against code before trusting them.

This is the **backend** edition. Keep one Spring Boot application unless the user explicitly authorizes extraction. Domain packages are not predetermined service boundaries.

Use one mode matching the request:

- **Maintain (default during implementation):** assess the change's boundary impact and refresh the living reference where facts changed.
- **Assess:** report evidence and unknowns for a named candidate; a recommendation to stay monolithic is valid.
- **Plan extraction:** only for an explicit migration-planning request; create a scoped plan using the extraction reference. Planning is not execution.

## Maintain alongside feature work

1. Inspect the approved change, including uncommitted and new files. Compare against the actual task-start state; an unborn Git repository has no valid HEAD baseline.
2. Review the affected interfaces, owners and dependencies using the repo-specific checklist below. Stay within the requested feature; surface unrelated coupling as a linked follow-up rather than silently refactoring it.
3. Run the relevant existing guard and behavioral checks when applicable. Distinguish checks actually run from prior evidence; a dependency test alone does not prove runtime compatibility.
4. Update affected entries in `references/project-state.md` with a source path or ticket/ADR, verification date, observed state and unresolved blocker. Replace stale claims; keep unaffected rows untouched. If the change has no migration impact, say so in the existing ticket/completion note without changing the reference just to update a timestamp.
5. When an agreed, enduring project decision changes this skill's checklist or extraction guidance, update the relevant SKILL.md section or reference in the same change and record the reason/evidence in the reference's maintenance log. Ordinary implementation facts go in project-state.md, not an ever-growing SKILL.md.
6. Report the migration impact, reference updates and unresolved risks in the task closeout. Keep the maintenance log compact; link old detail to primary artifacts rather than copying entire specs.

This is event-driven agent work, not a daemon or scheduled watcher. After manual/external edits, invoke `$mono-to-microservices refresh` to reconcile the reference. Do not silently relax ownership rules or tests to make an implementation appear extraction-ready.

## Backend review checklist

- Peer calls use approved named interfaces and explicit dependency allowances. Root-package code and shared helpers must not hide cross-domain orchestration.
- Identify each data owner, all readers/writers, cross-module queries/ORM references and transaction boundaries. Record actual cross-owner atomicity requirements instead of assuming distributed transactions will preserve them.
- Treat an in-process event differently from a durable message. Before moving a boundary, evaluate crash windows, publication guarantees, replay/order/duplication and consumer idempotency.
- For order, booking, payment and shipping interactions, identify the real source of truth and accepted recovery/reconciliation behavior. Do not infer refunds, reservations or compensation policies.
- Keep third-party adapters under the owner. A shared library or synchronous call chain can preserve coupling even after code moves into separate deployments.
- Default structural guard: `./mvnw verify`; inspect the build if it changes. Keep module discovery assertions and add approved seam tests when behavior exists.
- Link client contract effects to FE tickets. Never add frontend apps/screens to this repository.

## Extraction planning

Read [extraction-checklist.md](references/extraction-checklist.md) only for a candidate assessment or extraction plan. Record decisions in ADRs only after they are agreed, and use the configured central-spec/local-draft workflow for proposed work. Suggest `decoup-be-to-spec` / `decoup-be-to-ticket` as next user-invoked steps; do not launch them automatically.

Related installed disciplines: `codebase-design` for interface shape, `domain-modeling` for agreed language/ADRs, `research` for current primary-source facts, `code-review` for standards/spec fidelity. These support the request; they do not expand its authority.

Done means the affected facts are reconciled, validation is reported honestly, and blockers have owners or explicit unknowns. No percent-ready score without measurable criteria. No extraction, infrastructure, schema or product implementation is authorized by maintaining this skill.
