package dev.storylab.interactionservice.client;

import dev.storylab.interactionservice.client.dto.StoryInteractionContext;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class StoryClient {
    public final RestClient restClient;

    public  StoryClient(@LoadBalanced RestClient.Builder builder){
        this.restClient = builder
                .baseUrl("http://story-service")
                .build();
    }

    public StoryInteractionContext  getInteractionContext(Long storyId){
        return restClient
                .get()
                .uri("/internal/stories/{storyId}/interactionContext",
                        storyId)
                .retrieve()
                .body(StoryInteractionContext.class);
    }
}
