package dev.storylab.notificationservice.email;

public record EmailNotification(
    String recipient,
    String subject,
    String body
) {
}
