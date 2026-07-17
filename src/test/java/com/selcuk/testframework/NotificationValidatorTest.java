package com.selcuk.testframework;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests for NotificationValidator.
 * Verifies that all rules are wired together correctly and that the validator
 * accurately reports pass/fail outcomes across the full rule set.
 * These are the closest tests we have to end-to-end - a notification must
 * satisfy every rule to be considered valid.
 */
class NotificationValidatorTest {

    private NotificationValidator validator;

    // The validator is configured with all three rules before each test
    @BeforeEach
    void setUp() {
        validator = new NotificationValidator(List.of(
            new RecipientNotNullRule(),
            new BodyMaxLengthRule(160),
            new AllowedChannelRule(List.of("EMAIL", "SMS"))
        ));
    }

    @Test
    void validNotificationPassesAllRules() {
        Notification notification = new Notification("user@email.com", "EMAIL", "Hello");
        assertTrue(validator.isValid(notification));
    }

    // A single rule failure is enough to make the notification invalid
    @Test
    void notificationWithBodyTooLongFailsOneRule() {
        String body = "a".repeat(161);
        Notification notification = new Notification("user@email.com", "EMAIL", body);
        assertFalse(validator.isValid(notification));

        List<ValidationResult> results = validator.validate(notification);
        long failures = results.stream().filter(r -> !r.hasPassed()).count();
        assertEquals(1, failures);
    }

    // When all fields are invalid, every rule fails and three error messages are returned
    @Test
    void notificationFailingAllRulesReturnsThreeErrors() {
        Notification notification = new Notification(null, "WHATSAPP", null);
        assertFalse(validator.isValid(notification));

        List<ValidationResult> results = validator.validate(notification);
        long failures = results.stream().filter(r -> !r.hasPassed()).count();
        assertEquals(3, failures);
    }
}
