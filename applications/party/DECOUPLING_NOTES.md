# Party Module Decoupling Notes

## SECA Audit (`servicedef/secas.xml`)

### Internal SECAs (party-to-party, safe to keep)

| Trigger Service | Event | Action Service | Notes |
|---|---|---|---|
| `createPerson` | commit | `ensureNaPartyRole` | Assigns default `_NA_` role |
| `createPerson` | commit | `createMaritalStatus` | Conditional on `maritalStatusTypeId` |
| `createPartyGroup` | commit | `ensureNaPartyRole` | Assigns default `_NA_` role |
| `createAffiliate` | commit | `ensureNaPartyRole` | Assigns default `_NA_` role |
| `updatePerson` | invoke | `savePartyNameChange` | Tracks name history |
| `updatePerson` | invoke | `saveMaritalStatusChange` | Conditional on `maritalStatusTypeId` |
| `updatePartyGroup` | invoke | `savePartyNameChange` | Tracks name history |
| `createPartyRelationship` | invoke | `ensurePartyRoleFrom` | Conditional on `_NA_` role |
| `createPartyRelationship` | invoke | `ensurePartyRoleTo` | Conditional on `_NA_` role |
| `createPartyContactMech` | commit | `createPartyContactMechPurpose` | Conditional on `contactMechPurposeTypeId` |
| `createEmailAddressVerification` | commit | `sendVerifyEmailAddressNotification` | Async notification |
| `updatePassword` | commit | `sendUpdatePersonalInfoEmailNotification` | Async notification |

### Cross-Module SECAs (candidates for domain event replacement)

| Trigger Service | Event | Action Service | Notes |
|---|---|---|---|
| `createProductStoreRole` | invoke | `ensurePartyRole` | **Cross-module**: triggered by product-store operations |
| `createCommEventWorkEffort` | invoke | `createWorkEffort` | **Cross-module**: creates a work effort from communication event |
| `sendMailMultiPart` | in-validate | `createCommEventFromEmail` | **Cross-module**: email/communication integration |
| `sendMail` | in-validate | `createCommEventFromEmail` | **Cross-module**: email/communication integration |
| `sendMailMultiPart` | commit | `updateCommEventAfterEmail` | **Cross-module**: email/communication integration |
| `sendMail` | commit | `updateCommEventAfterEmail` | **Cross-module**: email/communication integration |
| `sendContentToFtp` | in-validate | `createCommEventFromFtpTransfer` | **Cross-module**: content/FTP integration |
| `sendContentToFtp` | commit | `setCommEventComplete` | **Cross-module**: content/FTP integration |
| `sendEmailToContactList` | commit | `setCommEventComplete` | **Cross-module**: marketing/email integration |
| `updateCommunicationEvent` | commit | `createSystemInfoNote` | **Cross-module**: notification system |
| `createCommunicationEvent` | commit | `createSystemInfoNote` | **Cross-module**: notification system |

### Decoupling Recommendations

1. **`createProductStoreRole` → `ensurePartyRole`**: Replace with a `PartyRoleRequired` domain
   event that the party module subscribes to.
2. **Email/Communication SECAs**: These are candidates for a `CommunicationEvent` domain event
   that the communication module publishes and the party module subscribes to (or vice versa).
3. **`createSystemInfoNote` triggers**: Replace with a generic `NotificationRequested` domain
   event.

## Cross-Application Import Audit

The following cross-application imports were found in the party module:

| File | Import | Target Module |
|---|---|---|
| `CommunicationEventServices.java` | `org.apache.ofbiz.content.data.DataResourceWorker` | content |
| `PartyContentWrapper.java` | `org.apache.ofbiz.content.content.ContentWorker` | content |
| `PartyContentWrapper.java` | `org.apache.ofbiz.content.content.ContentWrapper` | content |

All three imports reference the **content** module. No imports from accounting, order, product,
marketing, humanres, manufacturing, or workeffort were found.

### Remediation Plan

The content-module dependency is limited to two source files related to content wrapping
and communication event processing. These can be addressed by:

1. Extracting a `ContentService` API interface in a future `content-api` module.
2. Having the party module depend on `content-api` instead of the content implementation.
3. Alternatively, moving `PartyContentWrapper` to the content module since it primarily
   serves content-rendering concerns.
