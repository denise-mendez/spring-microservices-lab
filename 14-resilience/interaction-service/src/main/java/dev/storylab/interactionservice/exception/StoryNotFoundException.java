package dev.storylab.interactionservice.exception;

public class StoryNotFoundException extends RuntimeException {
    public StoryNotFoundException(Long id) {
        super("Story with id " + id + " not found");
    }
}
