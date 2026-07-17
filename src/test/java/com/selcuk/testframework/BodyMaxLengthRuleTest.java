package com.selcuk.testframework;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests for BodyMaxLengthRule.
 * Verifies that a notification body is present and within the character limit.
 * The boundary condition - a body of exactly 160 characters - is tested explicitly
 * as edge cases at the limit are a common source of bugs.
 */
class BodyMaxLengthRuleTest {

    private BodyMaxLengthRule rule;

    // Rule is configured with a 160 character limit, reflecting the standard SMS limit
    @BeforeEach
    void setUp() {
        rule = new BodyMaxLengthRule(160);
    }

    @Test
    void bodyWithinLimitPasses() {
        Notification notification = new Notification("user@email.com", "EMAIL", "Hello");
        ValidationResult result = rule.validate(notification);
        assertTrue(result.hasPassed());
    }

    // Boundary condition - exactly at the limit should pass
    @Test
    void bodyExactlyAtLimitPasses() {
        String body = "a".repeat(160);
        Notification notification = new Notification("user@email.com", "EMAIL", body);
        ValidationResult result = rule.validate(notification);
        assertTrue(result.hasPassed());
    }

    // Boundary condition - one character over the limit should fail
    @Test
    void bodyExceedingLimitFails() {
        String body = "a".repeat(161);
        Notification notification = new Notification("user@email.com", "EMAIL", body);
        ValidationResult result = rule.validate(notification);
        assertFalse(result.hasPassed());
        assertEquals("Body must not exceed 160 characters", result.getErrorMessage());
    }

    // Null, empty, and whitespace-only bodies are all considered missing
    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"   "})
    void nullOrEmptyBodyFails(String body) {
        Notification notification = new Notification("user@email.com", "EMAIL", body);
        ValidationResult result = rule.validate(notification);
        assertFalse(result.hasPassed());
        assertNotNull(result.getErrorMessage());
    }
}
