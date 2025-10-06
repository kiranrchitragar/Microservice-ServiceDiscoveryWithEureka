package com.consumer.Consumer.restClient;

import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class RestClientConfig {

    @Bean
    @LoadBalanced
    public RestClient.Builder loadRestClientBuilder(){
        return RestClient.builder();
    }

    @Bean
    public RestClient restClient(RestClient.Builder builder){
        return builder.baseUrl("http://provider") // service name mentioned in app.pros of provider
                .build();
    }
}
