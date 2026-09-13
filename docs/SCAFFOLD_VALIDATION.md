# Scaffold validation — 2026-09-06

## Verified

- `./mvnw -B -ntp verify` succeeds and produces one executable application JAR.
- Two tests pass: all ten intended modules are discovered; `ApplicationModules.verify()` accepts the initial dependency graph.
- Three isolated temporary Java fixtures confirm the rules are not vacuous: an undeclared peer API dependency fails; an explicit named API allowance succeeds; internal access still fails.
- Validation host: JDK 25.0.1, Maven 3.9.16 from the wrapper; compiler target is Java 21. A separate run on JDK 21 was not performed.
- All 21 skill directories match the pinned upstream source byte-for-byte, including supporting files and Codex metadata; the upstream license is preserved.
- Guide skill paths, local documentation links, single canonical AGENTS.md block, invocation policies and local-only Git state were checked.
- No remotes or commits exist. Skills and local tracker artifacts are not ignored by Git.

## Limits and caveats

No product behavior exists, so no feature, browser, provider, schema or end-to-end validation is claimed. Temporary negative fixtures were outside the delivered repositories and cleaned up automatically.

The generic bundled skill-creator validator rejects upstream's `disable-model-invocation` frontmatter key because that helper accepts a narrower schema. This is a helper limitation, not a changed skill: original SKILL.md files and upstream `agents/openai.yaml` invocation policies were preserved and separately audited. Repo-local discovery requires opening a task with this repository as its working directory; actual next-task skill selection was not exercised here.

Generated target/ is ignored. No initial commit was created, so the upstream code-review skill's fixed-commit comparison cannot yet be used; scaffold checks and direct artifact audits were used instead.
