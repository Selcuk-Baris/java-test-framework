# java-test-framework

A Java proof of concept demonstrating automated test design and object oriented programming principles, built around a notification dispatch system.

Co-authored by Selcuk Baris (Senior QE) & Claude Sonnet 4.6.

## The System

Before a notification is dispatched it must pass validation. A notification has three fields: a recipient, a channel, and a body. Each field has a rule governing what constitutes a valid value. A notification is only considered valid if it passes all rules.

## Prerequisites

- Java 21
- Maven 3.9+

## Running the Tests

```bash
mvn test
```

## Project Structure

```
src/main/java/com/selcuk/testframework/
├── Notification.java          - the object being validated
├── ValidationRule.java        - interface that all rules must implement
├── ValidationResult.java      - outcome of a single rule check
├── RecipientNotNullRule.java  - recipient must not be null, empty or whitespace
├── BodyMaxLengthRule.java     - body must be present and within 160 characters
├── AllowedChannelRule.java    - channel must be EMAIL or SMS (case sensitive)
└── NotificationValidator.java - runs all rules and returns results

src/test/java/com/selcuk/testframework/
├── RecipientNotNullRuleTest.java
├── BodyMaxLengthRuleTest.java
├── AllowedChannelRuleTest.java
└── NotificationValidatorTest.java
```

## OOP Principles Demonstrated

**Encapsulation** - fields on `Notification` are private and final. Data is only accessible through getter methods and cannot be modified after construction.

**Interfaces** - `ValidationRule` defines a contract that every rule must follow. The validator depends on the interface, not on any specific rule, meaning rules can be added or swapped without modifying the validator.

**Polymorphism** - the validator holds a list of `ValidationRule` objects and calls `validate()` on each. It has no knowledge of which specific rules it is running.

**Factory methods** - `ValidationResult` has a private constructor. Results are created through `ValidationResult.pass()` and `ValidationResult.fail()`, preventing invalid states.

## Test Coverage

| Test Class | Tests |
|---|---|
| `RecipientNotNullRuleTest` | 4 |
| `BodyMaxLengthRuleTest` | 6 |
| `AllowedChannelRuleTest` | 7 |
| `NotificationValidatorTest` | 3 |
| **Total** | **20** |

Tests cover happy path, failure scenarios, boundary conditions, and parameterised inputs across all rules.

## Exploratory Testing

This scripted test suite covers known scenarios but automated tests alone are not enough to ensure a quality product reaches production bug free. Exploratory testing would aim to uncover unknown unknowns like:

- If the allowed channels list is empty, does the validator fail every notification or behave unpredictably?
- If the same notification is submitted twice in quick succession, does the system handle it gracefully or dispatch duplicates?
- At what point does validation performance degrade - how does the validator behave when hundreds of rules are applied simultaneously?