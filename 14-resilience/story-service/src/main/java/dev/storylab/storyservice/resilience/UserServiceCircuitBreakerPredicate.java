package dev.storylab.storyservice.resilience;

import org.springframework.http.HttpStatus;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.ResourceAccessException;

import java.util.function.Predicate;

public class UserServiceCircuitBreakerPredicate implements Predicate<Throwable> {
    @Override
    public boolean test(Throwable throwable) {
        if(throwable instanceof ResourceAccessException) {
            return true;
        }

        if(throwable instanceof HttpServerErrorException ex) {
            return ex.getStatusCode()== HttpStatus.BAD_GATEWAY
                    || ex.getStatusCode()== HttpStatus.SERVICE_UNAVAILABLE
                    || ex.getStatusCode()== HttpStatus.GATEWAY_TIMEOUT;
        }

        return false;
    }
}
