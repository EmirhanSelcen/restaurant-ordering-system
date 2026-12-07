# Restaurant Ordering System - Domain Foundation

Domain foundation for a Java restaurant ordering system. The project contains domain classes and JUnit tests, without a main method or user interface.

## Contents

- Customer and menu item models
- Food, drink and dessert categories
- Menu catalog lookup, addition and removal with duplicate protection
- Order creation through a factory
- Order lines, quantity merging, item removal and exact totals
- Input validation and custom exceptions
- JUnit success and failure tests
- Maven build and JaCoCo coverage configuration

## Requirements

- JDK 17 or later
- Maven 3.9 or later

## Build and test

```sh
mvn clean verify
```

The test suite contains 52 test invocations. After verification, the coverage report is available at `target/site/jacoco/index.html`.
