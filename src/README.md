# Backend source layout

```text
main/java/com/decoup/
  DecoUpApplication.java
  <domain>/
    package-info.java        closed module, zero allowed peer dependencies
    api/package-info.java    named public interface "api"
    internal/package-info.java
main/resources/
  application.properties    application name only
test/java/com/decoup/
  ModularityTests.java       verifies discovery and dependency rules
```

| Domain | Intended ownership (not implemented) |
| --- | --- |
| identity | Identity and account-facing concerns; authentication policy remains to be decided. |
| marketplace | Offers for new/used decor items, with listing terminology. |
| order | Purchases of marketplace items, distinct from service bookings. |
| booking | Service offerings and bookings for decor work and PC assembly. |
| payment | Payment-facing concerns; provider and settlement/refund rules remain undecided. |
| shipping | Shipment-facing concerns and future shipping-provider integration. |
| chat | Conversations; transport and retention policy remain undecided. |
| notification | User notifications; channels and delivery rules remain undecided. |
| media | Media assets; storage provider and processing rules remain undecided. |
| search | Search capability; begin with the simplest justified implementation, not a separate engine. |

`marketplace` owns listings; `booking` owns service offerings and bookings. Do not add duplicate listing/service root modules without a real domain decision. Media and search are reserved modules, not a decision to deploy separate services.

Only add internal application/domain/infrastructure subpackages when actual code needs them. External HTTP controllers, when introduced, live within the owning module's internal transport area; the named `api` is an in-process module contract, not automatically an HTTP API.
