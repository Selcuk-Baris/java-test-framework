package com.selcuk.testframework;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests for RecipientNotNullRule.
 * Verifies that a notification is rejected when the recipient is missing,
 * and accepted when a valid recipient is provided.
 */
class RecipientNotNullRuleTest {

    private RecipientNotNullRule rule;

    // A fresh rule instance is created before each test to prevent any shared state between tests
    @BeforeEach
    void setUp() {
        rule = new RecipientNotNullRule();
    }

    @Test
    void validRecipientPasses() {
        Notification notification = new Notification("user@email.com", "EMAIL", "Hello");
        ValidationResult result = rule.validate(notification);
        assertTrue(result.hasPassed());
    }

    // Parameterised test runs once for each input - null, empty string, and whitespace only.
    // All three are treated as missing and should be rejected.
    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"   "})
    void invalidRecipientFails(String recipient) {
        Notification notification = new Notification(recipient, "EMAIL", "Hello");
        ValidationResult result = rule.validate(notification);
        assertFalse(result.hasPassed());
        assertNotNull(result.getErrorMessage());
    }
}
