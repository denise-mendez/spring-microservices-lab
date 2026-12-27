package dev.storylab.notificationservice.service;

import dev.storylab.notificationservice.client.UserServiceClient;
import dev.storylab.notificationservice.client.dto.NotificationContactResponse;
import dev.storylab.notificationservice.event.StoryLikedEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
public class NotificationService {
    private static final Logger log = LoggerFactory.getLogger(NotificationService.class);

    private final UserServiceClient userServiceClient;

    public  NotificationService(UserServiceClient userServiceClient){
        this.userServiceClient = userServiceClient;
    }

    public void handleStoryLiked(StoryLikedEvent event) {
        if(Objects.equals(event.actorAccountId(),
                event.storyAuthorAccountId())) {
            log.info("Skipping notification for storyId={} because is the author of the story",
                    event.storyId());
            return;
        }

        Long recipientAccountId = event.storyAuthorAccountId();

        NotificationContactResponse contact = userServiceClient.getNotificationContact(recipientAccountId);

        log.info("Notification contact resolved. storyId={}, recipientAccountId={}, " +
                "username={}, correlationId={}",
                event.storyId(),
                contact.accountId(),
                contact.username(),
                event.correlationId());
    }
}
