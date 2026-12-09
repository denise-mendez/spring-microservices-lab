package dev.storylab.storyservice.dto;

import dev.storylab.storyservice.entity.StoryStatus;

public record StoryInteractionContextResponse(
        Long storyId,
        Long authorId,
        String title,
        StoryStatus status
) {
}
