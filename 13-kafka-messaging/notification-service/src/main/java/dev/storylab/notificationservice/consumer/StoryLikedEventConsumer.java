package dev.storylab.notificationservice.consumer;

import dev.storylab.correlationid.common.CorrelationIdConstants;
import dev.storylab.notificationservice.event.StoryLikedEvent;
import dev.storylab.notificationservice.service.NotificationService;
import org.apache.logging.slf4j.MDCContextMap;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
@Component
public class StoryLikedEventConsumer {
    private static final Logger log = LoggerFactory.getLogger(StoryLikedEventConsumer.class.getName());

    private final NotificationService notificationService;

    public StoryLikedEventConsumer(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @KafkaListener(
            topics = "story-liked",
            groupId = "notification-service"
    )
    public void consume(
            StoryLikedEvent event
    ) {
        try(MDC.MDCCloseable ignored =
                MDC.putCloseable(
                        CorrelationIdConstants.CORRELATION_ID_MDC_KEY,
                        event.correlationId()
                )) {
            notificationService.handleStoryLiked(event);

            log.info("Received StoryLikedEvent: eventId={} storyId={} actorAccountId={}" +
                            "authorAccountId={} correlationid={}",
                    event.eventId(),
                    event.storyId(),
                    event.actorAccountId(),
                    event.storyAuthorAccountId(),
                    event.correlationId()
            );
        } catch (Exception ex) {
            log.error("Failed to process StoryLikedEvent. eventId={}, storyId={}",
                    event.eventId(),
                    event.storyId(),
                    ex);
            throw ex;
        }
    }
}
