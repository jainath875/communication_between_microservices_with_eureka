package com.interservice.consumer.resttemplate;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("api/rest-template")
@RequiredArgsConstructor
public class RestTemplateController {

    public final RestTemplateClient restTemplateClient;

    @GetMapping("/instance")
    public String getInstanceInfo() {
        // RestTemplate restTemplate = new RestTemplate();
        // String response = restTemplate.getForObject("http://localhost:8081/instance-info", String.class);
        // return response;
        return restTemplateClient.getInstanceInfo();    

    }
}
