package com.example.pricing;

import java.math.BigDecimal;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/prices")
public class PriceController {

    private static final Map<String, BigDecimal> PRICES = Map.of(
            "KEYBOARD", new BigDecimal("50.00"),
            "MOUSE", new BigDecimal("20.00"));

    private final CustomerClient customers;

    public PriceController(CustomerClient customers) {
        this.customers = customers;
    }

    @GetMapping("/{sku}")
    public BigDecimal price(@PathVariable String sku, @RequestParam String customer) {
        BigDecimal price = PRICES.get(sku);
        return "GOLD".equals(customers.tier(customer)) ? price.multiply(new BigDecimal("0.90")) : price;
    }
}
