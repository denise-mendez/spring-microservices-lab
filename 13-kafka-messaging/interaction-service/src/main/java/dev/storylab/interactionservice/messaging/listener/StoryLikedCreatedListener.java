package dev.storylab.interactionservice.messaging.listener;

import dev.storylab.interactionservice.messaging.event.StoryLikedCreated;
import dev.storylab.interactionservice.messaging.publisher.StoryLikedEventPublisher;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

@Component
public class StoryLikedCreatedListener {
    private final StoryLikedEventPublisher publisher;

    public StoryLikedCreatedListener(StoryLikedEventPublisher publisher) {
        this.publisher = publisher;
    }

    @TransactionalEventListener(
            phase = TransactionPhase.AFTER_COMMIT
    )
    public void onStoryLikeCreated(StoryLikedCreated event) {
        publisher.publish(event.event());
    }
}
