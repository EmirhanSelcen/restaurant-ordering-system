# Restaurant Ordering System - Domain Foundation

This foundation was extracted on 2 December 2026 from a complete prepared project for staged review and integration. It does not claim that the remaining implementation has not been prepared.

Included: Maven configuration, Customer, MenuItem, MenuCategory, validation helper, base/specific validation exceptions, and focused JUnit success/failure tests. There is no main method or UI.

Requires JDK 17+ and Maven 3.9+. Run `mvn clean verify`.

## Six-session review plan

1. 2 December: review and integrate this Maven/domain foundation; run its tests.
2. 3 December: review catalog management and its validation tests.
3. 4 December: review order lines, totals and item operations.
4. 5 December: review lifecycle and cash/card payment strategies.
5. 6 December: review failure cases, integration and SOLID; commit actual fixes.
6. 7 December: align UML/report with the final code and rerun verification.

The complete implementation already exists separately. Later commits should accurately describe integration, review fixes or real changes, with actual current timestamps. This six-day plan does not fulfill the assignment's two-week history requirement. No automatic daily pushes are scheduled.
