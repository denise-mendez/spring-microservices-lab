package dev.storylab.interactionservice.client;

import dev.storylab.interactionservice.client.dto.StoryInteractionContext;
import dev.storylab.interactionservice.exception.StoryNotFoundException;
import dev.storylab.interactionservice.exception.StoryServiceUnavailableException;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.ResourceAccessException;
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
        try {
            return restClient
                    .get()
                    .uri("/internal/stories/{storyId}/interaction-context",
                            storyId)
                    .retrieve()
                    .body(StoryInteractionContext.class);
        } catch (HttpClientErrorException.NotFound ex) {
            throw new StoryNotFoundException(storyId);
        } catch (ResourceAccessException ex) {
            throw new StoryServiceUnavailableException(ex);
        }
    }
}
