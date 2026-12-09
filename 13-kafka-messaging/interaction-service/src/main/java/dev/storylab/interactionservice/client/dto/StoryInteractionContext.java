package dev.storylab.interactionservice.client.dto;

public record StoryInteractionContext(
        Long storyId,
        Long authorId,
        String title,
        String status
) {
}
