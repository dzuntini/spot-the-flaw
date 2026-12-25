package com.example.reminders;

import java.math.BigDecimal;
import org.springframework.stereotype.Component;

@Component
public class PenaltyCalculator {

    private static final BigDecimal RATE = new BigDecimal("10");

    public BigDecimal calculate(Invoice invoice) {
        return invoice.getAmount().multiply(RATE);
    }
}
