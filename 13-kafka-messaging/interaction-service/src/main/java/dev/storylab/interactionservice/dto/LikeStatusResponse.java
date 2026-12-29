package dev.storylab.interactionservice.dto;

public record LikeStatusResponse(
        Long storyId,
        boolean liked
) {
}
