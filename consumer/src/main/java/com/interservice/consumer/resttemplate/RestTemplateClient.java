package com.interservice.consumer.resttemplate;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class RestTemplateClient {

    private final RestTemplate restTemplate;

    // private final String PRODUCER_INSTANCE_INFO_URL = "http://localhost:8081";
    private static final String PRODUCER_INSTANCE_INFO_URL = "http://producer";
    public String getInstanceInfo() {
        return restTemplate.getForObject(PRODUCER_INSTANCE_INFO_URL + "/instance-info", String.class);
    }
}

