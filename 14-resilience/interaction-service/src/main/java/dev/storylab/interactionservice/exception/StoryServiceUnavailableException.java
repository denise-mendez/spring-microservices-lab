package dev.storylab.interactionservice.exception;

public class StoryServiceUnavailableException extends RuntimeException {
    public StoryServiceUnavailableException(Throwable cause) {
        super(
                "Story Service currently unavailable",
                cause
        );
    }
}
