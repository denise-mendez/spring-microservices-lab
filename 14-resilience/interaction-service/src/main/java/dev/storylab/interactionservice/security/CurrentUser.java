package dev.storylab.interactionservice.security;

import dev.storylab.interactionservice.security.SecurityRole;

public record CurrentUser(
        Long userId,
        SecurityRole role
) {
}
