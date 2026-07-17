package com.selcuk.testframework;

import java.util.List;

/**
 * Ensures the notification is being sent via a supported channel.
 * The list of allowed channels is injected at construction time, making this rule
 * reusable if new channels are introduced without needing to rewrite the rule itself.
 * Channel matching is case sensitive - "EMAIL" is valid, "email" is not.
 */
public class AllowedChannelRule implements ValidationRule {

    private final List<String> allowedChannels;

    public AllowedChannelRule(List<String> allowedChannels) {
        this.allowedChannels = allowedChannels;
    }

    @Override
    public ValidationResult validate(Notification notification) {
        if (notification.getChannel() == null || !allowedChannels.contains(notification.getChannel())) {
            return ValidationResult.fail("Channel must be one of: " + allowedChannels);
        }
        return ValidationResult.pass();
    }
}
