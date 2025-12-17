package com.interservice.consumer.webClient;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/webclient")
public class WebClientController {

    private final ProducerWebClient producerWebClient;

    public WebClientController(ProducerWebClient producerWebClient) {
        this.producerWebClient = producerWebClient;
    }

    @GetMapping("/instance")
    public String getMessage() {
        return producerWebClient.getMessage();
    }
    
}
