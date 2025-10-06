package com.consumer.Consumer.restClient;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/rest-client")
public class RestClientController {

    // http://localhost:8080/rest-client/instance
    public RestClientController(ProviderRestClient providerRestClient) {
        this.providerRestClient = providerRestClient;
    }

    private ProviderRestClient providerRestClient;

    @GetMapping("/instance")
    public String getinstance(){
        return providerRestClient.getInstanceInfo();
    }

}
