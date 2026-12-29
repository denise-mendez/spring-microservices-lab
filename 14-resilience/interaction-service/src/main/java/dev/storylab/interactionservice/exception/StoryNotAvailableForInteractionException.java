package dev.storylab.interactionservice.exception;

public class StoryNotAvailableForInteractionException extends RuntimeException {
    public StoryNotAvailableForInteractionException(Long storyId) {
        super("Story not available: " + storyId);
    }
}
