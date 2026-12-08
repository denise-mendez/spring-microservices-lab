package dev.storylab.userservice.dto;

public record NotificationContactResponse(
        Long accountId,
        String username,
        String email
) {
}
