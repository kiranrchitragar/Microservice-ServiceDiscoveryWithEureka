package com.consumer.Consumer.restClient;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
@AllArgsConstructor
public class ProviderRestClient {
    private final RestClient restClient;

    public String getInstanceInfo(){
        return restClient.get().uri("/instance-info")
                .retrieve().body(String.class);
    }
}
