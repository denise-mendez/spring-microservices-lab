package dev.storylab.interactionservice.dto;

import java.time.LocalDateTime;

public record LikeResponse(
        Long id,
        Long storyId,
        Long accountId,
        LocalDateTime createdAt
) {
}
