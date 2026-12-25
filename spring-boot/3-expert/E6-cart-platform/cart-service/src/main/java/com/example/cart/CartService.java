package com.example.cart;

import java.math.BigDecimal;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class CartService {

    private final PricingClient pricing;

    public CartService(PricingClient pricing) {
        this.pricing = pricing;
    }

    public BigDecimal total(String customer, List<CartLine> lines) {
        BigDecimal total = BigDecimal.ZERO;
        for (CartLine line : lines) {
            BigDecimal price = pricing.price(line.sku(), customer);
            total = total.add(price.multiply(BigDecimal.valueOf(line.quantity())));
        }
        return total;
    }
}
