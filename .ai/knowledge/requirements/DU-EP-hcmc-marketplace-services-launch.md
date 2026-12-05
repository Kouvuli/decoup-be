---
id: DU-EP-hcmc-marketplace-services-launch
kind: epic
title: DecoUp marketplace and services launch
scope: shared
lifecycle: approved
revision: 6
approved_revision: 6
approval_evidence: User approved revision 6 and the backend account-capabilities addition by replying
  'ok' and explicitly invoking implement for account capabilities on 2026-09-22.
updated: '2026-09-22'
features:
- DU-SH-account-capabilities
- DU-SH-brand-visual-language
- DU-SH-marketplace-transaction-contract
- DU-SH-service-booking-contract
- DU-BE-account-capabilities
- DU-BE-marketplace-order-lifecycle
- DU-BE-service-booking-lifecycle
- DU-FE-marketplace-launch
- DU-FE-service-booking-launch
- DU-MB-account-capabilities
- DU-MB-marketplace-launch
- DU-MB-service-booking-launch
summary: Launch the first rollout of DecoUp's worldwide goods marketplace and home-decoration service-lead
  platform.
owner: decoup-be
status: CONFIRMED
adopted_from:
  path: ../../DecoUp/decoup-specs/epics/DU-EP-hcmc-marketplace-services-launch.md
  sha256: 2347f2f50368c0936f46a24ed3c0e660a77faed090304b5c960ea8c8b3d373bc
  body_sha256: 5cc7c8bc267c7b3842058b2e4a1335ea0cf6dc5a5456b1c138d4b3385384348c
---

# DecoUp marketplace and services launch

## Outcome

People can use DecoUp to buy or sell eligible goods and connect with independent home-decoration Service Providers. Marketplace Orders remain managed DecoUp transactions; service work is a lead-generation journey whose negotiation and payment occur outside DecoUp.

## Scope

DecoUp is intended for worldwide use. The first operational rollout remains Ho Chi Minh City, Vietnam, so launch policy and integrations target that market without making location a permanent product boundary. This Epic contains the first shared-contract, backend, web, and mobile Feature drafts. Existing service Feature IDs retain their historical `service-booking` slugs for reference stability while their current titles and requirements use service-lead terminology.

## Features

- [Account capabilities](../specs/shared/DU-SH-account-capabilities.md)
- [DecoUp visual language](../specs/shared/DU-SH-brand-visual-language.md)
- [Marketplace transaction contract](../specs/shared/DU-SH-marketplace-transaction-contract.md)
- [Service lead contract](../specs/shared/DU-SH-service-booking-contract.md)
- [Backend account access and capabilities](../specs/backend/DU-BE-account-capabilities.md)
- [Backend marketplace Order lifecycle](../specs/backend/DU-BE-marketplace-order-lifecycle.md)
- [Backend service lead lifecycle](../specs/backend/DU-BE-service-booking-lifecycle.md)
- [Marketplace launch experience](../specs/frontend/DU-FE-marketplace-launch.md)
- [Service lead launch experience](../specs/frontend/DU-FE-service-booking-launch.md)
- [Mobile account access and capabilities](../specs/mobile/DU-MB-account-capabilities.md)
- [Mobile marketplace launch](../specs/mobile/DU-MB-marketplace-launch.md)
- [Mobile service lead launch](../specs/mobile/DU-MB-service-booking-launch.md)

The retired combined draft remains at `DU-FE-marketplace-service-launch` for revision history and is not a current Feature.

## Success Measures

Observe the Ho Chi Minh City launch for four months. All new Service Providers receive Pro for the first three months; month four observes post-trial downgrade and voluntary paid conversion. Measure marketplace and service liquidity separately, Order completion, service lead acceptance/contact/hire/completion outcomes, response time, Review rate, complaints, provider retention, and trial-to-paid conversion.

After month four, approve numerical expansion thresholds from the observed baseline. Expansion also requires operational support capacity and a completed regional review covering identity, consumer protection, payment, shipping, prohibited items, data retention, and other applicable law. Until those gates pass, regional expansion is blocked without blocking continued Ho Chi Minh City operation.

## Out of Scope

- PC-assembly services at launch.
- DecoUp-owned inventory.
- A standalone delivery-driver marketplace.
- Multi-Seller checkout, auctions, and open provider bidding.
- Managed service Bookings, service deposits, milestones, payouts, or service-payment disputes.
- Generic third-party display advertising and a Premium Provider plan at launch.

## Open Questions

- None.

## Revision History

- Revision 6 approval: User approved the exact launch breakdown on 2026-09-22; status promoted without changing requirements.
- Revision 6: Added the backend account access and capabilities Feature required by the approved mobile account Feature; revision 5 approval remains historical and does not approve this change.
- Revision 5 approval: User approved the exact launch breakdown on 2026-09-22; status promoted without changing requirements.
- Revision 5: Added the dedicated mobile account access and capabilities Feature to the launch breakdown; revision 4 approval remains historical and does not approve this change.
- Revision 4 approval: User approved the exact launch breakdown on 2026-09-20; status promoted without changing requirements.
- Revision 4: Added the shared visual-language Feature to the launch breakdown; revision 3 approval remains historical and does not approve this change.
- Revision 3 approval: User approved the exact revision and testing seams on 2026-09-10; status promoted without changing requirements.
- Revision 3: Resolved the launch interview: four-month baseline, service lead-generation model, Free/Pro provider plans, marketplace protection rules, shared identity policy, backend boundaries, and mobile requirements. Service IDs remain stable although Booking is no longer a launch concept; not approved.
- Revision 2: Reframed DecoUp as worldwide with Ho Chi Minh City as the first rollout; confirmed launch measurement, shared-account capabilities, and the first shared/backend/mobile Feature set. The stable Epic ID remains unchanged to preserve references; not approved.
- Revision 1: Created as the lightweight parent for the two Features split from the oversized web launch draft; not approved.
