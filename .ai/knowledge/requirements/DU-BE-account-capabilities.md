---
id: DU-BE-account-capabilities
kind: feature
title: Backend account access and capabilities
scope: backend
surface: backend
lifecycle: approved
revision: 1
approved_revision: 1
approval_evidence: User approved revision 1, its testing seams, parent Epic revision 6, and the four-ticket
  breakdown by replying 'ok' and explicitly invoking implement for account capabilities on 2026-09-22.
updated: '2026-09-22'
epic: DU-EP-hcmc-marketplace-services-launch
related:
- DU-SH-account-capabilities
- DU-MB-account-capabilities
- DU-BE-marketplace-order-lifecycle
- DU-BE-service-booking-lifecycle
summary: Identity-owned phone access, recovery, sessions, independent capability verification, enforcement,
  appeals, and private-safe summaries.
owner: decoup-be
status: CONFIRMED
adopted_from:
  path: ../../DecoUp/decoup-specs/specs/backend/DU-BE-account-capabilities.md
  sha256: 9b102ddae83ba05700cd0a089186bd1bdf9fc5d7d43d19e415adcfcffef2f814
  body_sha256: b68b1cff73b7300703aed84c92483e76ba424e174f334879da94d5850a67dee6
---

# Backend account access and capabilities

## Problem

The approved shared and mobile account Features require authoritative phone access, recovery, session, evidence, capability, enforcement, appeal, and public-summary behavior. The backend currently has only an empty Identity module, so mobile cannot safely implement those journeys against an agreed owner contract.

## Scope

Define backend ownership and module seams for `DU-SH-account-capabilities` revision 2 and the backend authority required by `DU-MB-account-capabilities` revision 1. This is design only: no endpoint, schema, provider, regional policy, or product implementation is authorized.

## User Stories

### US-01 — Enter with one account

As an adult User, I can create or enter one account through a secure, non-enumerating phone OTP flow.

### US-02 — Recover and maintain access safely

As a User, I can verify recovery email, recover through a replacement phone, and have sessions expire or revoke predictably.

### US-03 — Activate capabilities independently

As a User, I can submit policy-required evidence for Seller and Service Provider activation without merging their state or creating another account.

### US-04 — Understand trust and enforcement state

As a participant, I receive private-safe capability summaries, explicit next actions, and eligible appeal outcomes for the affected Profile or account.

## Decisions and Contracts

- `identity` owns User Accounts, phone and recovery-email factors, OTP and recovery challenges, session authority, adult-confirmation records, private verification evidence, Seller and Service Provider Profiles, verification decisions, enforcement, appeals, and public capability summaries.
- Public browsing remains anonymous. Protected actions authorize against current session and capability state; clients cannot grant capabilities or set verification, enforcement, or appeal outcomes.
- Phone input is normalized with an explicit country code under regional policy. Request and verification responses resist account enumeration and expose bounded cooldown, expiry, replay, attempt, rate-limit, and retry outcomes.
- Successful OTP verification identifies a returning account or authorizes a short-lived new-account continuation. Account creation additionally requires an explicit 18-or-older confirmation; launch does not require birth-date storage.
- Verified email is optional for Buyer and Customer behavior but required, with verified phone, before either Seller or Service Provider activation. Email addition/change and recovery use explicit, expiring, replay-safe challenges.
- Recovery verifies the approved email challenge and a replacement phone, revokes prior sessions, and establishes a new authorized session without exposing whether an unverified recovery identifier belongs to an account.
- Session contracts expose active, expired, revoked, and temporarily unresolved outcomes. Logout and recovery revocation are idempotent; every protected operation reauthorizes its actor and target instead of trusting a client-preserved destination.
- Seller and Service Provider activation use separate policy-versioned requirements, submissions, evidence, decisions, and histories. Idempotency and expected-version checks prevent duplicate or stale submissions from producing conflicting outcomes.
- Profile state supports `not started`, `draft`, `submitted`, `more information required`, `activated`, `rejected`, and `suspended`, plus applicable `appeal pending` and `appeal resolved` outcomes. The backend returns the authorized next actions for the current actor and version.
- Identity owns private verification evidence and its access/lifecycle rules. External storage or verification providers, when selected, remain adapters behind Identity rather than new owners of account or capability decisions.
- Public Seller and Service Provider summaries remain distinct and contain only approved display, region, join/activity, response, rating, verification-claim, and enforcement fields. They exclude private contact, exact address, tax, raw evidence, identity-document, licence-document, and internal moderation data.
- Profile-scoped enforcement affects only that capability. Fraud, safety risk, or account compromise may suspend the whole User Account. Appeals preserve scope, evidence references, decision version, and outcome without disclosing unrelated moderation evidence.
- Peer modules consume only reviewed `identity :: api` summaries and authorization decisions. No module imports Identity internals, repositories, entities, or tables; dependencies remain explicit and acyclic.

## High-Level Design

Identity is the single backend authority for account access and participant capabilities. External client adapters translate mobile or web requests into Identity use cases without exposing provider credentials or persistence models. Marketplace and Services consume minimal capability summaries or authorization decisions through `identity :: api`; they do not write Identity state. Provider adapters deliver challenges or evaluate evidence behind Identity-owned policy and lifecycle rules.

## Low-Level Design

- Challenge commands accept a normalized contact candidate plus request context and return opaque challenge identity, expiry/cooldown, and safe outcome codes. Verification consumes the challenge once and records replay-safe results.
- A verified phone challenge yields either an authorized existing-account session or a short-lived new-account continuation. The latter creates an account only with adult confirmation and is duplicate-safe.
- Email verification binds a recovery factor to the authenticated account. Recovery requires valid email and replacement-phone challenges in one bounded flow, then atomically revokes prior sessions before issuing the replacement session.
- Session lookup and protected commands validate expiry, revocation, actor, capability, and target authorization. Responses distinguish denied, stale, rate-limited, conflict, unavailable, and retry-safe outcomes without leaking private state.
- Capability-requirement queries are keyed by Profile type, participant type, region, and policy version. Submission commands require verified-contact prerequisites, requirement version, expected Profile version, and an idempotency key.
- Evidence records retain owner, Profile scope, evidence type, storage/provider reference, integrity metadata, submission version, access scope, retention state, and decision references. Public projections never serialize private evidence fields.
- Resubmission after `more information required`, enforcement, and appeal commands use explicit current versions and return the authoritative state plus allowed next actions. A retry cannot create a second logical submission or appeal.
- Public and owner summaries are separate projections. Owner summaries may expose actionable status and safe reasons; public summaries expose only policy-approved claims. Seller and Service Provider identifiers and reputations remain independent under one stable User Account.
- Security-sensitive logs and events use stable internal identifiers and safe outcome categories, never OTP values, recovery credentials, raw evidence, or private contact fields.

## Data Modelling

Identity owns User Account, verified contact factor, challenge, session, adult-confirmation record, Seller Profile, Service Provider Profile, activation submission, private evidence record, verification decision, enforcement action, appeal, and public/owner summary projections. Each Profile has an independent identity, version, lifecycle, evidence set, decision history, enforcement state, appeal history, and reputation reference under one User Account. Provider-specific identifiers remain adapter references rather than domain identity.

## Acceptance Criteria

- AC-01 (US-01): Identity is the sole writer of account, contact-factor, challenge, session, capability, verification, enforcement, appeal, and public-summary state; peer modules use only reviewed API contracts.
- AC-02 (US-01): Phone request and verification normalize explicit country codes and return non-enumerating, bounded cooldown, expiry, replay, attempt, rate-limit, conflict, and retry outcomes.
- AC-03 (US-01): A new account is created only after successful phone verification and explicit 18-or-older confirmation, while a returning verified User receives an authorized session without another account.
- AC-04 (US-02): Session authority exposes active, expired, revoked, and temporarily unresolved outcomes; protected operations reauthorize current actor and target, and logout/revocation are idempotent.
- AC-05 (US-02): Verified-email recovery plus replacement-phone verification revokes prior sessions and establishes the replacement session without leaking account existence to an unverified requester.
- AC-06 (US-03): Seller and Service Provider activation enforce verified-phone/email prerequisites and separate policy-versioned requirements, submissions, evidence, versions, and outcomes under one User Account.
- AC-07 (US-03): Duplicate, stale, interrupted, or retried activation/evidence/resubmission commands cannot produce conflicting state or report success without authoritative persistence.
- AC-08 (US-04): Owner status exposes each Profile's authoritative state and allowed next actions, including eligible resubmission or appeal, without exposing private or unrelated moderation evidence.
- AC-09 (US-04): Public Seller and Service Provider summaries remain distinct, omit private evidence and contact fields, and never represent verification as a quality guarantee.
- AC-10 (US-04): Profile-scoped enforcement leaves the other capability intact; account-scoped enforcement affects all protected activity; appeals preserve and return the explicit affected scope.
- AC-11 (US-02): Contract behavior supports the approved mobile account Feature without requiring the backend to own client navigation, protected device storage, local drafts, or native accessibility behavior.

## Verification
- Contract tests cover new and returning phones without pre-verification enumeration, international normalization, OTP cooldown/expiry/replay/attempt/rate limits, adult confirmation, and duplicate account prevention.
- Session and recovery tests cover email-factor verification, invalid/expired/replayed recovery, replacement-phone verification, atomic prior-session revocation, active/expired/revoked/unresolved authority, and idempotent logout.
- Capability tests cover neither, either, and both Profiles; verified-contact prerequisites; distinct policy versions and evidence; duplicate/stale submissions; more-information resubmission; and no cross-Profile state leakage.
- Enforcement and summary tests cover every owner state and next action, profile- versus account-scoped suspension, eligible/ineligible appeals, distinct public summaries, and absence of private/internal fields.
- Security tests cover enumeration resistance, abuse limits, challenge/session replay, unauthorized evidence access, actor/target authorization, secret-safe logs, and public-projection field allowlists.
- Modulith verification covers explicit API-only dependencies, cycles, internal-package access, and continued discovery of all backend modules.

## Dependencies

- Parent Epic: `DU-EP-hcmc-marketplace-services-launch`.
- Shared account contract: approved `DU-SH-account-capabilities` revision 2.
- Mobile consumer contract: approved `DU-MB-account-capabilities` revision 1.
- Related backend consumers: `DU-BE-marketplace-order-lifecycle` and `DU-BE-service-booking-lifecycle`.
- Existing backend architecture: `../decoup-be/docs/ARCHITECTURE.md` relative to this repository.
- Production activation requires approved regional age, phone/email, identity/business/licence evidence, privacy, retention, rejection, suspension, and appeal policy.

## Out of Scope

- Java implementation, database schema, concrete HTTP endpoints, authentication/verification/storage provider selection, staff moderation tools, and microservice deployment.
- Passwords, social login, passkeys, biometric unlock, guardian accounts, organization members, employee roles, or a general multi-session/device policy beyond the approved recovery revocation behavior.
- Mobile navigation, protected device storage, local activation drafts, picker/camera behavior, and client accessibility implementation.

## Open Questions

- None.

## Revision History

- Revision 1 approval: User approved the exact revision and its testing seams on 2026-09-22; status promoted without changing requirements.
- Revision 1: Initial Identity-owned backend contract for the approved shared and mobile account-capability Features; not approved.
