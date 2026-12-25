package com.example.catalog;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Map;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PriceService {

    private static final Map<String, BigDecimal> RATES = Map.of(
            "EUR", BigDecimal.ONE,
            "USD", new BigDecimal("1.10"),
            "JPY", new BigDecimal("160"));

    private final ProductRepository products;

    public PriceService(ProductRepository products) {
        this.products = products;
    }

    @Cacheable(cacheNames = "price", key = "#productId")
    public BigDecimal price(Long productId, String currency) {
        return products.findById(productId).orElseThrow()
                .getPriceInEuros()
                .multiply(RATES.get(currency))
                .setScale(2, RoundingMode.HALF_UP);
    }

    @Transactional
    public void updatePrice(Long productId, BigDecimal newPrice) {
        products.findById(productId).orElseThrow().setPriceInEuros(newPrice);
    }
}
