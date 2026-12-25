package com.example.trips;

import java.math.BigDecimal;
import org.springframework.stereotype.Component;

@Component
public class PaymentProvider {

    private static final BigDecimal LIMIT = new BigDecimal("5000");

    public void charge(String customer, BigDecimal amount) {
        if (amount.compareTo(LIMIT) > 0) {
            throw new IllegalStateException("Payment declined");
        }
    }
}
