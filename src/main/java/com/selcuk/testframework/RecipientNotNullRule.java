package com.selcuk.testframework;

/**
 * Ensures every notification has a recipient before it can be dispatched.
 * Rejects null, empty, and whitespace-only values - all are considered missing.
 */
public class RecipientNotNullRule implements ValidationRule {

    @Override
    public ValidationResult validate(Notification notification) {
        if (notification.getRecipient() == null || notification.getRecipient().isBlank()) {
            return ValidationResult.fail("Recipient must not be null or empty");
        }
        return ValidationResult.pass();
    }
}
