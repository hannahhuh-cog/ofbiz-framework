<!--
Licensed to the Apache Software Foundation (ASF) under one
or more contributor license agreements.  See the NOTICE file
distributed with this work for additional information
regarding copyright ownership.  The ASF licenses this file
to you under the Apache License, Version 2.0 (the
"License"); you may not use this file except in compliance
with the License.  You may obtain a copy of the License at

http://www.apache.org/licenses/LICENSE-2.0

Unless required by applicable law or agreed to in writing,
software distributed under the License is distributed on an
"AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY
KIND, either express or implied.  See the License for the
specific language governing permissions and limitations
under the License.
-->

# OFBiz Monolith Decoupling Plan

## Overview

This document tracks the progress of decoupling OFBiz's monolithic application
modules into a modular architecture with explicit API boundaries, DTOs replacing
raw `GenericValue` at module boundaries, and domain events replacing cross-module
SECA triggers.

## Architecture

### API Modules (`-api`)

Each application module gets a companion `-api` module containing:

- **Service interfaces**: Java interfaces defining the module's public contract
- **DTOs**: Data Transfer Objects replacing raw `GenericValue` at boundaries
- **Domain events**: Events published when significant things happen in the module

API modules are located at `applications/<module>-api/` and are auto-discovered
by `settings.gradle`.

### Domain Event Infrastructure

Located in `framework/event/`, this provides:

- `DomainEvent` — base class for all domain events
- `DomainEventPublisher` — interface for publishing events
- `DomainEventSubscriber` — functional interface for receiving events
- `SynchronousDomainEventPublisher` — in-process synchronous implementation

### Module Ownership

`applications/module-ownership.xml` documents which module owns which entities.
This is the governance file that enforces entity access boundaries:

1. Only the owning module may write to its entities via Delegator
2. Other modules must use the owning module's service API
3. Cross-module view entities should eventually be refactored

## Phase Status

| Phase | Module | Status | PR |
|-------|--------|--------|----|
| 0 | Infrastructure Setup | In Progress | — |
| 1 | Party API | Not Started | — |
| 2 | Content API | Not Started | — |
| 3 | WorkEffort API | Not Started | — |
| 4 | HumanRes API | Not Started | — |
| 5 | Product API | Not Started | — |
| 6 | Manufacturing API | Not Started | — |
| 7 | Accounting API | Not Started | — |
| 8 | Order API | Not Started | — |
| 9 | Marketing API | Not Started | — |
| 10 | SECA-to-Event Migration | Not Started | — |
| 11 | Integration Testing | Not Started | — |

## Critical Path

```
S0 → S1 → S2 → S5 → S7 → S8 → S9 → S10 → S11
```

Parallelizable pairs:
- S2 (Content) ∥ S4 (HumanRes)
- S6 (Manufacturing) ∥ S7 (Accounting)
- S3 (WorkEffort) can overlap with S5 (Product) once S2 is done

## Dependency Graph

```
S0 (Infrastructure)
├── S1 (Party API)
│   ├── S2 (Content API)
│   │   ├── S3 (WorkEffort API)
│   │   │   └── S6 (Manufacturing API)
│   │   └── S5 (Product API)
│   │       ├── S6 (Manufacturing API)
│   │       ├── S7 (Accounting API)
│   │       └── S8 (Order API)
│   │           └── S9 (Marketing API)
│   └── S4 (HumanRes API)
└── S10 (SECA-to-Event Migration)
    └── S11 (Integration Testing)
```
