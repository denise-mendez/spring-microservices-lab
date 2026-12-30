package dev.storylab.storyservice.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.client.ResourceAccessException;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(StoryNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErrorResponse handleStoryNotFound(StoryNotFoundException snfe) {
        return new ErrorResponse(
                HttpStatus.NOT_FOUND.value(),
                "STORY_NOT_FOUND",
                snfe.getMessage()
        );
    }

//    @ExceptionHandler(UserServiceUnavailableException.class)
//    @ResponseStatus(HttpStatus.SERVICE_UNAVAILABLE)
//    public ErrorResponse UserServiceUnavailable(UserServiceUnavailableException usue) {
//        return new ErrorResponse(
//                HttpStatus.SERVICE_UNAVAILABLE.value(),
//                "DOWNSTREAM_SERVICE_UNAVAILABLE",
//                "Unable to retrieve the requested information."
//        );
//    }
}
