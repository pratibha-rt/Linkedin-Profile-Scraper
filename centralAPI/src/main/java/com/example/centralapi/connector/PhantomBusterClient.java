package com.example.centralapi.connector;

import com.example.centralapi.DTOs.PhantomSearchQuery;
import com.example.centralapi.configuration.PhantomBusterProperties;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;
import reactor.util.retry.Retry;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

@Component
public class PhantomBusterClient {

    private final WebClient webClient;

    public PhantomBusterClient(WebClient webClient, PhantomBusterProperties props) {
        this.webClient = webClient.mutate()
                .baseUrl(props.getBaseUrl())
                .defaultHeader("X-Phantombuster-Key", props.getApiKey())
                .build();
    }

    public String runLinkedinSearch (String agentId, PhantomSearchQuery query) {

        Map<String, Object> response = new HashMap<>();
        response.put("search", query.getSearch());
        response.put("sessionCookie", query.getSessionCookie());
        response.put("numberOfResults", query.getNumberOfResults());

        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("id", agentId);
        requestBody.put("argument", response);

        return webClient.post()
                .uri("/agents/launch")
                .bodyValue(requestBody)
                .retrieve()
                .bodyToMono(String.class)
                .retryWhen(Retry.fixedDelay(5, Duration.ofSeconds(15))
                        .filter(ex -> ex instanceof WebClientResponseException &&
                                ((WebClientResponseException) ex) .getStatusCode() == HttpStatus.TOO_MANY_REQUESTS))
                .doOnNext(res -> System.out.println("PhantomBuster response: " + res))
                .doOnError(e -> e.printStackTrace()) //logging for error
                .block();
    }

    public String fetchAlumniProfiles (String agentId) {

        return webClient.get()
                .uri (uriBuilder -> uriBuilder
                        .path("/agents/fetch-output")
                        .queryParam("id", agentId)
                        .build())
                .retrieve()
                .bodyToMono(String.class)
                .block();


    }

}
