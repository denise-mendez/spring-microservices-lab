package dev.storylab.interactionservice.service;

import dev.storylab.interactionservice.client.StoryClient;
import dev.storylab.interactionservice.client.dto.StoryInteractionContext;
import dev.storylab.interactionservice.exception.StoryNotAvailableForInteractionException;
import org.springframework.stereotype.Component;

@Component
public class StoryInteractionValidator {
    private final StoryClient storyClient;
    private final String PUBLISHED_STATUS = "PUBLISHED";

    public StoryInteractionValidator(StoryClient storyClient) {
        this.storyClient = storyClient;
    }

    public StoryInteractionContext requirePublishedStory(Long storyId){
        StoryInteractionContext context = storyClient.getInteractionContext(storyId);

        if(!context.status().equals(PUBLISHED_STATUS)){
            throw new StoryNotAvailableForInteractionException(storyId);
        }

        return context;
    }
}
