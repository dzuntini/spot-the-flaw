package com.example.pricing;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class CustomerClient {

    private final RestClient restClient;

    public CustomerClient(RestClient.Builder builder, @Value("${customer.url}") String url) {
        this.restClient = builder.baseUrl(url).build();
    }

    public String tier(String customer) {
        return restClient.get()
                .uri("/customers/{customer}/tier", customer)
                .retrieve()
                .body(String.class);
    }
}
