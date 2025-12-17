package com.interservice.consumer.webClient;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProducerWebClient {

    private final WebClient webClient;

    public String getMessage() {
        return webClient.get()
                .uri("/instance-info")
                .retrieve()
                .bodyToMono(String.class)
                .block();
    }
    
}
