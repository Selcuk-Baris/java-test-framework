package com.selcuk.testframework;

/**
 * Represents the outcome of a single validation rule check.
 * Every rule returns one of these - either a pass or a fail with a reason.
 */
public class ValidationResult {

    private final boolean passed;
    private final String errorMessage;

    // Private constructor - results can only be created through the pass() and fail() methods below.
    // This prevents invalid states such as a result that is marked as passed but also has an error message.
    private ValidationResult(boolean passed, String errorMessage) {
        this.passed = passed;
        this.errorMessage = errorMessage;
    }

    // Use these factory methods to create results - they make the intent clear at the call site
    public static ValidationResult pass() {
        return new ValidationResult(true, null);
    }

    public static ValidationResult fail(String errorMessage) {
        return new ValidationResult(false, errorMessage);
    }

    public boolean hasPassed() {
        return passed;
    }

    public String getErrorMessage() {
        return errorMessage;
    }
}
