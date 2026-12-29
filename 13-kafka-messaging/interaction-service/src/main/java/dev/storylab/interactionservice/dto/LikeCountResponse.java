package dev.storylab.interactionservice.dto;

public record LikeCountResponse(
        long storyId,
        long count
) {
}
