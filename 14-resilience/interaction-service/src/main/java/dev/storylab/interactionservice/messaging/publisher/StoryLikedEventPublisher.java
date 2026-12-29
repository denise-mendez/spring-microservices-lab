package dev.storylab.interactionservice.messaging.publisher;

import dev.storylab.interactionservice.messaging.event.StoryLikedEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class StoryLikedEventPublisher {
    private static final String TOPIC = "story-liked";
    private final KafkaTemplate<String, StoryLikedEvent> kafkaTemplate;

    private static final Logger log = LoggerFactory.getLogger(StoryLikedEventPublisher.class);
    public StoryLikedEventPublisher(KafkaTemplate<String, StoryLikedEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void publish(StoryLikedEvent event) {
        kafkaTemplate.send(
                TOPIC,
                event.storyId().toString(),
                event
        ).whenComplete((result, exception) -> {
            if (exception != null) {
                log.error("Failed to Publish StoryLikedEvent {}",
                        event.eventId(),
                        exception);
            }

            log.info("Published StoryLikedEvent {} to topic {}, partition {}, offset {}",
                    event.eventId(),
                    TOPIC,
                    result.getRecordMetadata().partition(),
                    result.getRecordMetadata().offset());
        });
    }
}
