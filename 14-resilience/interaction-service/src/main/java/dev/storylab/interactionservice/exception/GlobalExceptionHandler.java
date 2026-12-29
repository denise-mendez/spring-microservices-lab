package dev.storylab.interactionservice.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(StoryNotFoundException.class)
    public ErrorResponse handleStoryNotFound(StoryNotFoundException snfe) {
        return new ErrorResponse(
                HttpStatus.NOT_FOUND.value(),
                "STORY_NOT_FOUND",
                snfe.getMessage()
        );
    }

    @ExceptionHandler(StoryNotAvailableForInteractionException.class)
    public ErrorResponse handleStoryNotAvailable(StoryNotAvailableForInteractionException snafie) {
        return new ErrorResponse(
                HttpStatus.NOT_FOUND.value(),
                "STORY_NOT_FOUND",
                snafie.getMessage()
        );
    }
}
