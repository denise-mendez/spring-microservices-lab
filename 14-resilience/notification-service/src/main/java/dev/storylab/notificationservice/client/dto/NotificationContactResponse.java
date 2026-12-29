package dev.storylab.notificationservice.client.dto;

public record NotificationContactResponse(
        Long accountId,
        String username,
        String email
) {
}
