package com.selcuk.testframework;

/**
 * Ensures the notification body is present and within the allowed character limit.
 * The limit is configurable at construction time - 160 characters is used by default
 * in our tests, reflecting the standard SMS character limit.
 * Two distinct failure cases are handled separately to give clear error messages.
 */
public class BodyMaxLengthRule implements ValidationRule {

    private final int maxLength;

    public BodyMaxLengthRule(int maxLength) {
        this.maxLength = maxLength;
    }

    @Override
    public ValidationResult validate(Notification notification) {
        if (notification.getBody() == null || notification.getBody().isBlank()) {
            return ValidationResult.fail("Body must not be null or empty");
        }
        if (notification.getBody().length() > maxLength) {
            return ValidationResult.fail("Body must not exceed " + maxLength + " characters");
        }
        return ValidationResult.pass();
    }
}
