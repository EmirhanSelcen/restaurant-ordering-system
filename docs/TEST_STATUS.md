# Test verification

Validation date: 10 December 2026 (Europe/Istanbul).
Environment: Eclipse Adoptium OpenJDK 17.0.18, Apache Maven 3.9.9, Windows.
Command: `.\mvnw.cmd -B clean verify` (Maven Wrapper).
Result: **BUILD SUCCESS**.

| Test class | Tests | Failures | Errors | Skipped |
| --- | ---: | ---: | ---: | ---: |
| MenuTest | 12 | 0 | 0 | 0 |
| ModelTest | 26 | 0 | 0 | 0 |
| OrderFactoryTest | 3 | 0 | 0 | 0 |
| OrderLineTest | 4 | 0 | 0 | 0 |
| OrderTest | 33 | 0 | 0 | 0 |
| PaymentTest | 26 | 0 | 0 | 0 |
| RestaurantServiceTest | 22 | 0 | 0 | 0 |
| **Total** | **126** | **0** | **0** | **0** |

JaCoCo line coverage: 136/136.

JaCoCo branch coverage: 62/62.

Parameterized invocations count separately. Measured coverage does not prove the absence of defects. All five concrete custom exception types have asserted rejection tests. The shared RestaurantException base is exercised through its subclasses.

Production-source inspection found no main method, Scanner, console output or system-clock reads. No external card network, database or concurrent runtime is implemented. The test and coverage reports can be regenerated with the command above.

The final English report is included at the project root.
