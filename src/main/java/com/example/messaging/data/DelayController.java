package com.example.messaging.data;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;

@RestController
class DelayController {

    private final RestClient restClient;

    DelayController(RestClient restClient) {
        this.restClient = restClient;
    }

    @GetMapping("/testvt")
    ResponseEntity<?> testvt() {
        return restClient
                .get()
                .uri("https://httpbin.org/delay/5")
                .retrieve()
                .body(String.class)
                .transform(ResponseEntity::ok);
    }
}
