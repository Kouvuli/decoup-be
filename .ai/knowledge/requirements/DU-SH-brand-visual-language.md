---
id: DU-SH-brand-visual-language
kind: reference
of_kind: feature
title: DecoUp visual language
summary: Warm, photo-led color, typography and native component roles for an accessible DecoUp mobile
  visual language.
owner: decoup-web
source: ../decoup-web/.ai/knowledge/requirements/DU-SH-brand-visual-language.md
pinned:
  revision: 2
  lifecycle: approved
  sha256: dd0a6c7a246f53033fc9146ac9462cf0f88648a414ed4ae5cbaffe0c73d449fe
status: CONFIRMED
adopted_from:
  path: ../decoup-specs/specs/shared/DU-SH-brand-visual-language.md
  sha256: cc03d6572e6e85c4c57c7a4447ca13127df599994c831e20b0f8b155351c2f58
---

> Copy of `DU-SH-brand-visual-language` owned by **decoup-web** (revision 2). Edit it there; `ai-skills knowledge check` flags this copy when the owner moves.

# DecoUp visual language

## Problem

The first mobile mapping established accessible color and typography roles but did not carry the reference direction through navigation, overlays, sheets, cards and actions. Its navy dark appearance and generic controls make the development mock feel separate from the warm, photo-led DecoUp experience.

## Scope

Define shared visual intent and the mobile component language needed by the approved launch Features. The images in the sibling mobile checkout's `docs/design-concepts/` directory remain reference material whose origin and reuse rights have not been established; they are visual authority for hierarchy and character, not production assets or permission to copy pixels. This Feature does not change product behavior or require the web client to adopt these roles without its own approved scope revision.

## User Stories

### US-01 — Recognize actions and highlights

As a participant, I can identify primary actions, secondary emphasis, and occasional highlights consistently in either appearance.

### US-02 — Read content comfortably

As a participant, I can read display headings and body text with Vietnamese diacritics at my chosen text size on Android and iOS.

### US-03 — Recognize native controls and surfaces

As a participant, I can move between photo-led content, sheets, cards and actions through one coherent DecoUp component language that still behaves natively on my platform.

## Decisions and Contracts

Revision 2 proposes the following appearance-aware roles:

| Role | Light | Dark |
| --- | --- | --- |
| Primary action fill / text | `#C62828` / `#FFFFFF` | `#C62828` / `#FFFFFF` |
| Accent text and icons | `#C62828` | `#FF6B6B` |
| Background / surface | `#FFFFFF` / `#FFFFFF` | `#1B1715` / `#28211E` |
| Primary / secondary text | `#211B18` / `#6B5E56` | `#FFF8F4` / `#D6C8C0` |
| Subtle emphasis fill | `#FFF4F2` | `#3A2523` |
| Occasional highlight fill / text | `#F4C95D` / `#17202E` | `#FFD66B` / `#17202E` |

- Red remains the primary action and navigation accent. Yellow is limited to small, non-interactive callouts or badges; it is not a second action, selection, warning, or status color. Every highlighted meaning also appears in text or an accessible label.
- Display headings use a platform serif; body and control text use the system sans face with regular or medium emphasis rather than display weight. The mobile mapping uses `ui-serif` on iOS and `serif` on Android, with no bundled font or screenshot-derived logo.
- The visual world is warm and editorial: photography leads, warm white or warm-charcoal surfaces support it, and red is reserved for actions, selection and navigation. Dark appearance is a deliberate warm adaptation, not a navy recoloring or image inversion.
- Repeated native UI uses one recognizable family: circular icon controls over photography, compact pill labels, rounded sheet/card surfaces, restrained dividers, and native tab/navigation semantics. Platform components, iconography, motion and accessibility behavior remain native rather than pixel-cloned.
- The concept images establish hierarchy and character but not exact measurements, copied assets, factual copy or product behavior. Existing mobile Feature specs own the screen flows and state rules.
- Sources: `reference-buyer-room-idea-products.jpg`, `reference-customer-provider-request.jpg`, `reference-seller-storefront-listing-order.jpg`, `reference-provider-profile-idea-lead.jpg`, `concept-shared-explore-search-inbox.jpg`, and `concept-account-switch-and-create.jpg` in the mobile repository's `docs/design-concepts/` directory. Its README describes each image's flow and cautions.

## High-Level Design

The shared roles map to one appearance-aware mobile theme and a small justified primitive set behind `src/shared/ui/index.ts`. Photo-led screens combine immersive imagery with accessible scrims and native overlay controls; information-heavy screens and sheets use warm surfaces with restrained red actions. Typography separates expressive headings from readable body/control copy. iOS and Android share intent while retaining their own navigation, sheet, icon and Back conventions.

## Low-Level Design

- Export appearance roles and small typography, spacing and radius scales only through the existing shared UI entrypoint. Keep platform serif selection inside the typography mapping and use native text scaling.
- Initial spacing steps: `4`, `8`, `12`, `16`, `24`, `32`; radius steps: `8`, `16`. Initial typography roles: display `32/38`, title `24/30`, body `16/24`, label `14/20` (font size/line height in density-independent points). These are draft implementation candidates and may be revised after native evidence.
- Add shared primitives only when an approved screen needs the same structure in at least two places. Candidate families are action buttons, photo-overlay controls, pills, Listing rows/cards and sheet surfaces; screen composition remains private to its domain.
- Review the missing `expo-ui` guidance before selecting sheet, button or native-control implementations. Use SF Symbols/system materials on iOS and Material counterparts on Android rather than introducing a cross-platform web icon vocabulary.
- On a dark surface, use a visible warm-neutral boundary when the red fill alone does not identify a control. The action remains red with white text.
- Preserve sufficient contrast for text and meaningful graphics in both modes, visible focus/selection and state cues beyond color, and legibility under text scaling. Avoid clipping or truncating Vietnamese diacritics.
- Validate Vietnamese-first copy while keeping layouts ready for longer localized strings. If the proposed palette, typography or component language fails native checks, revise this draft and obtain exact-revision approval before implementation proceeds.

## Acceptance Criteria

- AC-01 (US-01): The draft identifies each warm color role and both appearance values, including yellow highlights that never replace red actions or convey meaning by color alone.
- AC-02 (US-01): On approved mobile surfaces, role colors update with appearance; normal text has at least `4.5:1` contrast, large text and meaningful graphical controls at least `3:1`, and highlighted text remains legible in both modes.
- AC-03 (US-02): Platform serif headings and system sans body text render Vietnamese diacritics without clipping on Android and iOS at default and enlarged text sizes.
- AC-04 (US-02): Theme roles and justified shared primitives export only through `src/shared/ui/index.ts`; no screenshot-derived logo, copied reference asset, sibling source import or competing theme/component tree is introduced.
- AC-05 (US-03): Repeated photo controls, sheets, Listing rows/cards, actions and navigation states use one coherent component language while retaining iOS and Android semantics, touch targets, focus behavior and reduced-motion support.

## Verification
- Validate shared-spec metadata and links with `npm run catalog` and `npm run check` in this repository.
- After approval and mobile implementation, run mobile `npm run check` and an Expo bundle export; these establish structure and bundling only.
- Check the actual app on Android and iOS in light/dark appearance with default/enlarged text, Vietnamese diacritics, red/yellow role distinction, sheet/navigation behavior, touch targets, contrast and reduced motion. Record platform/OS/build and mark unavailable device checks as not run.

## Dependencies

- Parent Epic: `DU-EP-hcmc-marketplace-services-launch`.
- Mobile consumption requires exact-revision approval of this Feature and the corresponding draft revisions of `DU-MB-marketplace-launch` and `DU-MB-service-booking-launch`.
- Reference workflow: `docs/shared-brand-native-ui.md`; mobile architecture and source-image notes remain in the sibling mobile checkout's `docs/` directory.
- Native component selection still needs the mobile repository's missing `expo-ui` guidance reviewed before implementation; this draft does not install a runtime package.

## Out of Scope

- Product behavior, copied reference imagery, logo or bundled font assets, web implementation, runtime package selection, Trello publication, and treating concept imagery as production content.

## Open Questions

- None. Exact revision approval is pending; native findings may require another draft revision.

## Revision History

- Revision 2 approval: User approved the exact revision and its testing seams on 2026-09-21; status promoted without changing requirements.
- Revision 2: Draft warm editorial light/dark roles, Vietnamese-first typography use, and a native component language for photo overlays, sheets, cards, actions and navigation; revision 1 approval remains historical.
- Revision 1 approval: User approved the exact revision and its testing seams on 2026-09-20; the listed candidate values are approved for this Feature's mobile mapping without changing requirements.
- Revision 1: Initial image-derived visual-language draft, including restricted yellow highlights; not approved.
