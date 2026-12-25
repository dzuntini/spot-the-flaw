package com.example.cart;

import java.math.BigDecimal;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class PricingClient {

    private final RestClient restClient;

    public PricingClient(RestClient.Builder builder, @Value("${pricing.url}") String url) {
        this.restClient = builder.baseUrl(url).build();
    }

    public BigDecimal price(String sku, String customer) {
        return restClient.get()
                .uri("/prices/{sku}?customer={customer}", sku, customer)
                .retrieve()
                .body(BigDecimal.class);
    }
}
