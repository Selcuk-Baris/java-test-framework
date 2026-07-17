package com.selcuk.testframework;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests for AllowedChannelRule.
 * Verifies that only supported channels are accepted.
 * Channel matching is case sensitive - lowercase variants are explicitly tested
 * as they are a common source of integration bugs.
 */
class AllowedChannelRuleTest {

    private AllowedChannelRule rule;

    @BeforeEach
    void setUp() {
        rule = new AllowedChannelRule(List.of("EMAIL", "SMS"));
    }

    // Both supported channels should pass
    @ParameterizedTest
    @ValueSource(strings = {"EMAIL", "SMS"})
    void allowedChannelPasses(String channel) {
        Notification notification = new Notification("user@email.com", channel, "Hello");
        ValidationResult result = rule.validate(notification);
        assertTrue(result.hasPassed());
    }

    // Unsupported channels and lowercase variants should all be rejected
    @ParameterizedTest
    @ValueSource(strings = {"email", "sms", "WHATSAPP", "PUSH"})
    void invalidChannelFails(String channel) {
        Notification notification = new Notification("user@email.com", channel, "Hello");
        ValidationResult result = rule.validate(notification);
        assertFalse(result.hasPassed());
        assertNotNull(result.getErrorMessage());
    }

    @Test
    void nullChannelFails() {
        Notification notification = new Notification("user@email.com", null, "Hello");
        ValidationResult result = rule.validate(notification);
        assertFalse(result.hasPassed());
        assertNotNull(result.getErrorMessage());
    }
}
