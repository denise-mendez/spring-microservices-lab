package dev.storylab.storyservice.client;

import dev.storylab.storyservice.client.dto.AuthorSummary;
import dev.storylab.storyservice.exception.UserServiceUnavailableException;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.stereotype.Component;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientResponseException;

@Component
public class UserClient {
//    private static final Logger log = LoggerFactory.getLogger(UserClient.class);
    private final RestClient restClient;

    public UserClient(@LoadBalanced RestClient.Builder builder) {
        this.restClient = builder
                .baseUrl("http://user-service")
                .build();
    }

 //   @Retry(name = "userService")
    @CircuitBreaker(name = "userService")
    public AuthorSummary getUserByAccountId(Long accountId) {
//        try {
            return restClient
                    .get()
                    .uri("/api/users/accounts/{accountId}", accountId)
                    .retrieve()
                    .body(AuthorSummary.class);
//        } catch (RestClientResponseException ex) {
//            log.error("User Service returned",
//                    ex.getStatusCode().value(), ex);
//            throw ex;
//        } catch (ResourceAccessException ex) {
//            log.error("User Service communication failure", ex);

//            throw new UserServiceUnavailableException(
//                    "Unable to communicate with User Service", ex
//            );
//        }
    }
}
