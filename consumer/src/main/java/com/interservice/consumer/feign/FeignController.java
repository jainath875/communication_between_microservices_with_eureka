package com.interservice.consumer.feign;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("api/feign")
@RequiredArgsConstructor

public class FeignController {
    private final ProducerFeignClient producerFeignClient;

    @GetMapping("/instance")
    public String getInstanceInfo() {
        return producerFeignClient.getInstanceInfo();
    }
}
