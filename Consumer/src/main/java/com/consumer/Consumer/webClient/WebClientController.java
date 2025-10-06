package com.consumer.Consumer.webClient;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/web-client")
public class WebClientController {

    private final ProviderWebClient providerWebClient;

    public WebClientController(ProviderWebClient providerWebClient) {
        this.providerWebClient = providerWebClient;
    }

    @GetMapping("/instance")
    public Mono<String> getInstance(){
        return providerWebClient.getInstanceInfo();
    }
}
