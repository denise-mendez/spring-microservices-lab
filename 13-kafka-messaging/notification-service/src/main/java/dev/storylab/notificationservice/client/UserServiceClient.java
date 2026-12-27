package dev.storylab.notificationservice.client;

import dev.storylab.notificationservice.client.dto.NotificationContactResponse;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.Objects;

@Component
public class UserServiceClient {
    private final RestClient restClient;

    public UserServiceClient(@Qualifier("loadBalancedRestClientBuilder")
            RestClient.Builder builder) {
        this.restClient = builder
                .baseUrl("http://USER-SERVICE")
                .build();
    }

    public NotificationContactResponse getNotificationContact(Long accountId){
        NotificationContactResponse response = restClient.get()
                .uri("/internal/users/accounts/{accountId}/notification-contact",
                        accountId)
                .retrieve()
                .body(NotificationContactResponse.class);

        return Objects.requireNonNull(response, "User service returned an empty notification contact");
    }
}
