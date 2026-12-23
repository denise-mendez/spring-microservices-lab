package dev.storylab.notificationservice.event;

import java.time.Instant;
import java.util.UUID;

public record StoryLikedEvent(//Unique identifier of the event
                              UUID eventId,
                              //Liked story
                              Long storyId,
                              String storyTitle,
                              //Who liked the story
                              Long actorAccountId,
                              //Who should be notified
                              Long storyAuthorAccountId,
                              //Original HTTP request
                              String correlationId,
                              //When the interaction occurred
                              Instant occurredAt) {
}
