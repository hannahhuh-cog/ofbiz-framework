# OFBiz Decoupling Migration Log

## Phase 0: Structural Groundwork

### 1. Multi-Project Gradle Build Conversion

#### What was done

- Created `framework/build.gradle` that compiles all framework component sources
  (base, entity, security, datafile, minilang, common, service, catalina, entityext,
  webapp, widget, testtools, webtools, start) as a single unified subproject.
- Created `build.gradle` for each application module: datamodel, party, securityext,
  content, workeffort, product, manufacturing, accounting, humanres, order, marketing,
  commonext.
- Updated `settings.gradle` to include `-api` module subprojects alongside existing
  component discovery.
- The root project's `build.gradle` is **unchanged** and remains the authoritative
  build. It compiles all source together as before, ensuring zero behavioral change.

#### Subproject compilation status

| Module        | Independent Compilation | Notes |
|---------------|------------------------|-------|
| framework     | Yes                    | All framework source compiles as one unit |
| content       | Yes                    | No circular dependencies |
| workeffort    | Yes                    | Depends on framework + content |
| All -api modules | Yes                 | Only contain package-info.java scaffolding |
| party         | **No** (disabled)      | Groovy imports from accounting, product |
| product       | **No** (disabled)      | Java imports from order (circular) |
| order         | **No** (disabled)      | Java imports from product (circular) |
| accounting    | **No** (disabled)      | Java imports from order, party, product |
| manufacturing | **No** (disabled)      | Java imports from order, product |
| marketing     | **No** (disabled)      | Java imports from party, product |
| securityext   | **No** (disabled)      | Java imports from party, product |
| humanres      | **No** (disabled)      | Depends on party (which has disabled compilation) |
| commonext     | **No** (disabled)      | Groovy imports from product |
| datamodel     | N/A                    | XML entity definitions only, no source |

#### Circular dependency analysis

The following cross-module compile-time cycles prevent independent subproject
compilation:

1. **product <-> order** (Java):
   - `product` imports: `OrderReadHelper`, `ShoppingCart`, `ShoppingCartItem`,
     `ProductPromoWorker`, `CheckOutHelper` from `order`
   - `order` imports: many product classes (`ProductWorker`, `CategoryWorker`, etc.)

2. **party -> accounting** (Groovy only):
   - `party` Groovy files import `InvoiceWorker`, `PaymentWorker`,
     `BillingAccountWorker` from `accounting`
   - `accounting` Java imports from `party`

3. **party -> product** (Groovy only):
   - `party` Groovy files import `CatalogWorker` from `product`
   - `product` Java imports from `party`

#### What needs to happen next (Phase 1+)

To enable independent compilation for all modules:

1. **Extract shared interfaces to `-api` modules**: Move the classes that cause
   circular dependencies into the corresponding `-api` modules. For example:
   - `OrderReadHelper`, `ShoppingCart` interfaces -> `order-api`
   - `ProductWorker`, `CategoryWorker` interfaces -> `product-api`
   - `InvoiceWorker`, `PaymentWorker` interfaces -> `accounting-api`
   - `ContactMechWorker`, `PartyWorker` interfaces -> `party-api`

2. **Update import dependencies**: Change modules to depend on `-api` modules
   instead of implementation modules. E.g., `product` depends on `order-api`
   (not `order`), breaking the cycle.

3. **Migrate external dependencies**: Currently the `framework/build.gradle` uses
   `api` scope for all external dependencies so they are transitively available to
   application subprojects. In later phases, each module should declare only the
   external dependencies it actually needs, and framework should use `implementation`
   for dependencies that are not part of its public API.

4. **Root project delegation**: Once all modules compile independently, the root
   project's source aggregation (`sourceSets.main.java.srcDirs = getDirectoryInActiveComponentsIfExists(...)`)
   should be replaced with `implementation project(':...')` dependencies on all
   subprojects. This is the final step in the multi-project conversion.

5. **Enable subproject tests**: Framework and application subproject tests are
   currently disabled because they require the full OFBiz runtime environment
   (Derby DB, FreeMarker templates, locale bundles, etc.). Once the runtime
   classpath is properly configured per-subproject, tests can be re-enabled.

### 2. API Module Scaffolding

Created `-api` subproject directories for all decoupling target modules:
- `applications/party-api/`
- `applications/content-api/`
- `applications/workeffort-api/`
- `applications/product-api/`
- `applications/accounting-api/`
- `applications/order-api/`
- `applications/manufacturing-api/`
- `applications/humanres-api/`
- `applications/marketing-api/`

Each contains:
- `build.gradle` with `java-library` plugin, depending only on `:framework`
- `src/main/java/org/apache/ofbiz/{module}/api/package-info.java` placeholder

All `-api` modules compile independently.

### 3. Domain Event Bus

Created event bus infrastructure in
`framework/service/src/main/java/org/apache/ofbiz/service/event/`:

- **`DomainEvent`**: Base class with `eventType`, `timestamp`, `payload` fields.
- **`DomainEventPublisher`**: Interface for publishing events.
- **`DomainEventSubscriber`**: Interface for subscribing to events, with optional
  event type filtering.
- **`DomainEventBus`**: In-memory implementation supporting both `SYNC` and `ASYNC`
  dispatch modes. Uses `CopyOnWriteArrayList` for thread-safe subscriber management
  and a daemon thread pool for async dispatch.
- **`ServiceEngineEventBus`**: Bridge implementation that translates domain events
  to OFBiz service calls via `LocalDispatcher.runAsync()`, enabling gradual migration
  from SECA-based event handling.

All event bus classes pass checkstyle validation.

### 4. Issues and Known Limitations

- **No existing Java/Groovy source was modified** in this phase.
- **No XML configs or service definitions were modified**.
- **No entity model files were moved**.
- The `gradle-wrapper.jar` is not committed to the repo; it must be generated via
  `gradle/init-gradle-wrapper.sh` before building.
- Framework subproject tests fail when run independently due to missing runtime
  resources (FreeMarker templates, locale bundles, etc.) that span multiple
  framework components. Tests are disabled at the subproject level; the root
  project runs all tests successfully.
