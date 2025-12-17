package com.interservice.consumer.restClient;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("api/rest-client")
@RequiredArgsConstructor
public class RestClientController {

    private final ProviderRestClient providerRestClient;

    @GetMapping("/instance")
    public String getInstanceInfo() {
        // RestClient restClient = RestClient.create();
        // String response = restClient.get()
        //     .uri("http://localhost:8081/instance-info")
        //     .retrieve()
        //     .body(String.class);
        // return response;
        return providerRestClient.getInstanceInfo();
    }
            
    
}
