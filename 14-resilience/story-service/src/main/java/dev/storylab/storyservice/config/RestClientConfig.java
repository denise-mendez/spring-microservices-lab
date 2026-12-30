package dev.storylab.storyservice.config;

import dev.storylab.correlationid.common.CorrelationIdInterceptor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.web.client.RestClient;

import java.time.Duration;

@Configuration
public class RestClientConfig {
    @Value("${resilience.http.user.connect-timeout}")
    Duration connectionTimeout;
    @Value("${resilience.http.user.read-timeout}")
    Duration readTimeout;


    @Bean
    @Primary
    public RestClient.Builder restClientBuilder(){
        return RestClient.builder();
    }

    @Bean
    @LoadBalanced
    public RestClient.Builder loadBalancedRestClientBuilder(CorrelationIdInterceptor correlationIdInterceptor){
        SimpleClientHttpRequestFactory requestFactory = new SimpleClientHttpRequestFactory();
        requestFactory.setConnectTimeout(connectionTimeout);
        requestFactory.setReadTimeout(readTimeout);

        return RestClient.builder()
                .requestFactory(requestFactory)
                .requestInterceptor(correlationIdInterceptor);
    }

    @Bean
    public CorrelationIdInterceptor correlationIdInterceptor(){
        return new CorrelationIdInterceptor();
    }
}
