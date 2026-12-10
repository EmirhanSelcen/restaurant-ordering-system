# Restaurant Ordering System - Advanced OOP Final Project

**Student:** Emirhan Selcen

**Student number:** 230303034

Java 17 domain classes and JUnit 5 tests for a small restaurant. There is no main method, console menu or user interface; unit tests execute the behavior.

## Build and test

Requirements: JDK 17 or later. Maven Wrapper is included and downloads Maven 3.9.9 automatically. A separate Maven installation is optional.

Windows (PowerShell):

```powershell
.\mvnw.cmd clean verify
```

macOS / Linux:

```sh
./mvnw clean verify
```

If an unzip utility does not retain the executable flag, run `chmod +x mvnw` first. With Maven already installed, `mvn clean verify` is also supported.

The first build downloads Maven dependencies and requires internet access. Open pom.xml as a Maven project in IntelliJ IDEA or Eclipse to use the IDE test runner. The JAR is a library, not an executable program.

The verified suite contains **126 test invocations**, with zero failures, errors or skipped tests. See docs/TEST_STATUS.md. A fresh build creates the coverage report at target/site/jacoco/index.html.

## Domain operations

| Operation | API |
| --- | --- |
| Retrieve the menu | RestaurantService.getMenu() |
| Add, find or remove a catalog item | Menu.addItem, Menu.getItem, Menu.removeItem |
| Create an order | RestaurantService.createOrder(id, customer) |
| Retrieve an order | RestaurantService.getOrder(id) |
| Add an item to an order | Order.addItem(menu.getItem(itemId), quantity) |
| Remove a complete order line | Order.removeItem(itemId) |
| Calculate an order total | Order.getTotal() |
| Pay an order | Order.pay(PaymentStrategy) |
| Cancel an order | Order.cancel() |

## Order rules

- Menu items belong to FOOD, DRINK or DESSERT categories. Customer, MenuItem, OrderLine and Payment are immutable records.
- Orders start OPEN. Only OPEN orders can be edited, paid or cancelled. PAID and CANCELLED are terminal states. Empty orders can be cancelled but cannot be paid.
- Adding the same item merges quantities. Quantities must be positive and cannot overflow an integer. Conflicting item snapshots with the same identifier are rejected.
- Removing an item removes the whole line. Removing an unknown line throws a custom exception.
- Prices must be positive. Money uses BigDecimal with exact cents; fractional cents are rejected. The empty order total is 0.00. All amounts use one implicit currency.
- Catalog lists and order lines are immutable snapshots. Removing a catalog item cannot change an existing order total.
- Identifiers are trimmed, case-sensitive and unique within their catalog or order store.

## Payment strategies

**CashPayment:** tender must be non-negative and cover the total. The receipt contains the bill, tender and exact change.

**CardPayment:** the card must be unexpired, the total must fit the per-payment limit, and authorization must be approved. Expiry is valid through its named month. Expiry and payment month are supplied as YearMonth parameters; the system clock is never read. A card charges exactly the total and gives no change.

Payment failure leaves the order OPEN without a receipt and permits retry. Null receipts or receipts for the wrong amount are rejected before PAID is set. Card processing is a deterministic simulation, without a bank connection or card credentials. Strategies do not represent a wallet or shared balance.

## Design and exceptions

Strategy separates payment algorithms from Order. An injected OrderFactory separates creation from registration; DefaultOrderFactory constructs the aggregate. This is a simple factory abstraction. RestaurantService coordinates menu access and order registration; Order owns line and lifecycle rules.

RestaurantException is the unchecked base for ValidationException, NotFoundException, DuplicateException, OrderStateException and PaymentException. Rejected operations throw clear domain exceptions rather than printing errors or returning null. An absent order receipt is exposed as an empty Optional.

Tests cover successful operations and failures, terminal states, invalid inputs, duplicates, payment retry, exact totals, overflow, substituted factories and immutable snapshots. Pure totals and read-only accessors have no legitimate failure state after invariant validation; boundary results are tested. See docs/TEST_MATRIX.md for the public API mapping and [docs/class-diagram.md](docs/class-diagram.md) for the rendered class diagram and docs/UML.mmd for its editable source.

## Scope and structure

The system is in-memory and designed for single-threaded tests. Persistence, concurrency, stock, taxes, discounts, refunds, authentication and external payment gateways are outside scope. The low-level Order API accepts valid MenuItem values independently of the catalog; normal callers obtain items through Menu.

- src/main/java/edu/restaurant/: domain, service, strategies and exceptions
- src/test/java/edu/restaurant/: seven JUnit test classes
- docs/: UML, API test mapping and recorded validation
- pom.xml: Maven, JUnit and JaCoCo configuration

The generated target/ directory is excluded from version control. The final English report is included at the project root: [Advanced OOP Final Report - Emirhan Selcen.docx](Advanced%20OOP%20Final%20Report%20-%20Emirhan%20Selcen.docx).

## Continuous integration

The workflow in [.github/workflows/tests.yml](.github/workflows/tests.yml) is configured to run the Maven Wrapper verification on GitHub pushes and pull requests using Java 17. It also saves the test and coverage reports as a workflow artifact. Local test results are recorded in docs/TEST_STATUS.md; the actual status of each remote run appears on the repository Actions page.
