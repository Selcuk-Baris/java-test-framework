package com.selcuk.testframework;

/**
 * Represents a notification to be dispatched by the system.
 * A notification is immutable - once created, its contents cannot be changed.
 * This ensures the object passed to the validator is the same one that gets dispatched.
 */
public class Notification {

    // Private fields prevent anything outside this class from modifying the data directly
    private final String recipient;
    private final String channel;
    private final String body;

    public Notification(String recipient, String channel, String body) {
        this.recipient = recipient;
        this.channel = channel;
        this.body = body;
    }

    // Data is only accessible through these getter methods - this is encapsulation
    public String getRecipient() {
        return recipient;
    }

    public String getChannel() {
        return channel;
    }

    public String getBody() {
        return body;
    }

    // Provides a readable summary of the notification, useful when debugging failed tests
    @Override
    public String toString() {
        return "Notification{recipient='" + recipient + "', channel='" + channel + "', body='" + body + "'}";
    }
}
