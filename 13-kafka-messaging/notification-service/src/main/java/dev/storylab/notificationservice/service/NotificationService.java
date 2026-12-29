package dev.storylab.notificationservice.service;

import dev.storylab.notificationservice.client.UserServiceClient;
import dev.storylab.notificationservice.client.dto.NotificationContactResponse;
import dev.storylab.notificationservice.email.EmailNotification;
import dev.storylab.notificationservice.email.EmailSender;
import dev.storylab.notificationservice.event.StoryLikedEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
public class NotificationService {
    private static final Logger log = LoggerFactory.getLogger(NotificationService.class);

    private final UserServiceClient userServiceClient;
    private final EmailSender emailSender;

    public  NotificationService(UserServiceClient userServiceClient,
                                EmailSender emailSender) {
        this.userServiceClient = userServiceClient;
        this.emailSender = emailSender;
    }

    public void handleStoryLiked(StoryLikedEvent event) {
        if(Objects.equals(event.actorAccountId(),
                event.storyAuthorAccountId())) {
            log.info("Skipping notification for storyId={} because is the author of the story",
                    event.storyId());
            return;
        }

        NotificationContactResponse author = userServiceClient.getNotificationContact(event.storyAuthorAccountId());
        NotificationContactResponse actor = userServiceClient.getNotificationContact(event.actorAccountId());

        EmailNotification notification = new EmailNotification(
                author.email(),
                "Someone liked your Story",
                actor.username() + " liked " + event.storyTitle() + "."
        );
        emailSender.send(notification);

        log.info("Notification contact resolved. eventId={}, storyId={}, recipientAccountId={}, " +
                "username={}, correlationId={}",
                event.eventId(),
                event.storyId(),
                author.accountId(),
                author.username(),
                event.correlationId());
    }
}
