package com.selcuk.testframework;

/**
 * The contract that every validation rule must follow.
 * Any class that implements this interface must provide a validate() method.
 * This allows the validator to run any rule without knowing its specific implementation.
 */
public interface ValidationRule {
    ValidationResult validate(Notification notification);
}
