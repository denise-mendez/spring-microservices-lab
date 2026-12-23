package dev.storylab.notificationservice.service;

import dev.storylab.notificationservice.event.StoryLikedEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
public class NotificationService {
    private static final Logger log = LoggerFactory.getLogger(NotificationService.class);

    public void handleStoryLiked(StoryLikedEvent event) {
        if(Objects.equals(event.actorAccountId(),
                event.storyAuthorAccountId())) {
            log.info("Skipping notification for storyId={} because is the author of the story");
            return;
        }

        Long recipientAccountId = event.storyAuthorAccountId();

        log.info("Story like notification required. storyId={}, recipientAccountId={}, " +
                "correlationId={}",
                event.storyAuthorAccountId(),
                recipientAccountId,
                event.correlationId());
    }
}
