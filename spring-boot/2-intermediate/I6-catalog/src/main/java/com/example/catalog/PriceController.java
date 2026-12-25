package com.example.catalog;

import java.math.BigDecimal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/products/{id}/price")
public class PriceController {

    private final PriceService service;

    public PriceController(PriceService service) {
        this.service = service;
    }

    @GetMapping
    public BigDecimal price(@PathVariable Long id, @RequestParam(defaultValue = "EUR") String currency) {
        return service.price(id, currency);
    }

    @PutMapping
    public void update(@PathVariable Long id, @RequestParam BigDecimal amount) {
        service.updatePrice(id, amount);
    }
}
