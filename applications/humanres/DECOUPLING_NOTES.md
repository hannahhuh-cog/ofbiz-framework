# HumanRes Decoupling Notes

## Cross-Module Java Imports

### HumanResEvents.java

`applications/humanres/src/main/java/org/apache/ofbiz/humanres/HumanResEvents.java` imports:

- `org.apache.ofbiz.party.party.PartyHelper` (line 38) — used in
  `getCurrentEmployeeDetails()` and `getChildComps()` to resolve party
  display names via `PartyHelper.getPartyName(delegator, partyId, false)`.

This is the **only** direct Java-level dependency on the `party` module.

## Cross-Module Service References (services.xml)

`applications/humanres/servicedef/services.xml` defines services that
operate on entities owned by or shared with other modules:

### Party-owned entities used by HumanRes services

| Service | Entity | Notes |
|---------|--------|-------|
| `createPartyQual` / `updatePartyQual` / `deletePartyQual` | `PartyQual` | Party qualification CRUD |
| `createPartyResume` / `updatePartyResume` / `deletePartyResume` | `PartyResume` | Party resume CRUD |
| `createPartySkill` / `updatePartySkill` / `deletePartySkill` | `PartySkill` | Party skill CRUD |
| `createPartyBenefit` / `updatePartyBenefit` / `deletePartyBenefit` | `PartyBenefit` | Party benefit CRUD |
| `createPartyQualType` / `updatePartyQualType` / `deletePartyQualType` | `PartyQualType` | Reference-data CRUD |
| `createEmployee` | `Person`, `PostalAddress`, `TelecomNumber` | Creates a party with role and contact details |
| `createInternalJobPosting` / `updateInternalJobPosting` | `EmploymentApp` | References `applyingPartyId`, `approverPartyId` |
| `createEmplLeave` / `updateEmplLeave` | `EmplLeave` | References `approverPartyId` |
| `getCurrentPartyEmploymentData` | — | Accepts `partyId`, returns employment/position data |
| `createPerfReview` / `createPerfReviewItem` | `PerfReview`, `PerfReviewItem` | Reference `employeePartyId` |

### Entity cross-references in HumanResEvents.java

The Java code queries the following entities that belong to or are shared
with the `party` module:

- `PartyGroup` — to check if a party is a group/department
- `PartyRelationship` (type `GROUP_ROLLUP`) — to navigate the org hierarchy
- `EmplPositionFulfillment` — links positions to party members

## Summary

HumanRes has a significant dependency on the Party module at both the
Java and service-definition level. The primary coupling points are:

1. **`PartyHelper`** utility class (Java import)
2. **Party-owned entity CRUD** services defined in humanres `services.xml`
3. **`partyId`-based lookups** throughout the HR org-tree logic

The `humanres-api` module declares `party-api` as a dependency to model
this relationship at the API boundary.
