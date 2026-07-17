package com.selcuk.testframework;

import java.util.ArrayList;
import java.util.List;

/**
 * Orchestrates validation by running all configured rules against a notification.
 * Rules are injected at construction time, meaning the validator has no knowledge
 * of which specific rules it is running - it simply executes them and collects results.
 * This design allows rules to be added, removed, or swapped without touching this class.
 */
public class NotificationValidator {

    private final List<ValidationRule> rules;

    public NotificationValidator(List<ValidationRule> rules) {
        this.rules = rules;
    }

    // Returns one result per rule, allowing callers to inspect exactly which rules passed or failed
    public List<ValidationResult> validate(Notification notification) {
        List<ValidationResult> results = new ArrayList<>();
        for (ValidationRule rule : rules) {
            results.add(rule.validate(notification));
        }
        return results;
    }

    // Convenience method for a simple pass/fail answer across all rules
    public boolean isValid(Notification notification) {
        return validate(notification).stream().allMatch(ValidationResult::hasPassed);
    }
}
