# Content Module – Party Decoupling Notes

## Overview

This document catalogs cross-module dependencies between the content module
(`applications/content/`) and the party module (`applications/party/`).

The content module does **not** have any direct Java `import` statements
referencing `org.apache.ofbiz.party.*` packages. However, several source files
reference party-related concepts through the OFBiz entity engine (e.g.,
`partyId` fields, `PartyNameView` entity queries, `ContentRole` party
associations). These represent implicit coupling that should be mediated
through the `party-api` module in a fully decoupled architecture.

## Files with Party-Related Dependencies

### `ContentManagementServices.java`
- **Path:** `org/apache/ofbiz/content/ContentManagementServices.java`
- **Dependency type:** Entity field references
- **Details:** The `updateSiteRoles` service uses `partyId` from the service
  context to create and manage `ContentRole` records that associate content
  with parties. References `partyId` at lines 438, 440, 453, 478, 505.

### `ContentWorker.java`
- **Path:** `org/apache/ofbiz/content/content/ContentWorker.java`
- **Dependency type:** Method parameters, entity field references
- **Details:** `findContentForRendering()` accepts `partyId` and `roleTypeId`
  parameters to resolve party-specific alternate content via `ContentRole`
  lookups. Several `renderContentAsText()` overloads pass `partyId` through.
  References at lines 124, 170, 182, 369, 372, 378, 380.

### `ContentPermissionServices.java`
- **Path:** `org/apache/ofbiz/content/content/ContentPermissionServices.java`
- **Dependency type:** Entity field references, permission checking
- **Details:** The `checkContentPermission` service extracts `partyId` from
  the context or `userLogin` to check content permissions via
  `EntityPermissionChecker.checkPermissionMethod()` and `ContentRole` entity
  lookups. References at lines 112, 113, 119, 126, 127, 166, 208, 234, 235.

### `ContentKeywordIndex.java`
- **Path:** `org/apache/ofbiz/content/content/ContentKeywordIndex.java`
- **Dependency type:** Entity queries (`PartyNameView`)
- **Details:** Queries `PartyNameView` entity to index party names as content
  keywords from `ContentRole`, `DataResourceRole`, and direct party-content
  associations. References at lines 95, 109, 148.

### `DataEvents.java`
- **Path:** `org/apache/ofbiz/content/data/DataEvents.java`
- **Dependency type:** Entity field references
- **Details:** Uses `userLogin.get("partyId")` for entity lookups when
  processing data resource events. Reference at line 287.

### `SurveyWrapper.java`
- **Path:** `org/apache/ofbiz/content/survey/SurveyWrapper.java`
- **Dependency type:** Field storage, entity field references
- **Details:** Stores `partyId` as a member field and uses it to query
  `SurveyResponse` records filtered by party. Also passes `partyId` into
  template contexts. References at lines 67, 88–89, 100, 104, 111–112, 226,
  345, 353, 364.

### `PdfSurveyServices.java`
- **Path:** `org/apache/ofbiz/content/survey/PdfSurveyServices.java`
- **Dependency type:** Entity field references
- **Details:** Extracts `partyId` from the service context and passes it
  through to survey response creation. References at lines 234, 246.

## Summary

| File | Import Type | Party Concepts Used |
|------|-------------|-------------------|
| `ContentManagementServices.java` | Entity fields | `partyId`, `ContentRole` |
| `ContentWorker.java` | Method params, entity fields | `partyId`, `roleTypeId`, `ContentRole` |
| `ContentPermissionServices.java` | Entity fields, permission | `partyId`, `ContentRole`, `EntityPermissionChecker` |
| `ContentKeywordIndex.java` | Entity queries | `PartyNameView`, `ContentRole`, `DataResourceRole` |
| `DataEvents.java` | Entity fields | `partyId` via `userLogin` |
| `SurveyWrapper.java` | Member field, entity fields | `partyId`, `SurveyResponse` |
| `PdfSurveyServices.java` | Entity fields | `partyId`, `SurveyResponse` |

**Total files with party dependencies:** 7

## Decoupling Strategy

These files use `partyId` as opaque string identifiers passed through entity
engine queries rather than importing party module classes directly. To fully
decouple:

1. Party-related lookups (e.g., `PartyNameView` in `ContentKeywordIndex`)
   should be replaced with calls to `PartyService` from `party-api`.
2. Permission checks involving party roles should use `PartyService` or a
   dedicated permission API rather than direct entity queries.
3. Survey and content management services should accept party identifiers
   through the `party-api` DTOs where appropriate.
