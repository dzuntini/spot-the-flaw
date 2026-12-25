package com.example.subscriptions;

import java.math.BigDecimal;
import org.springframework.stereotype.Service;

@Service
public class PricingService {

    public BigDecimal monthlyPrice(SubscriptionType type) {
        switch (type) {
            case STANDARD:
                return new BigDecimal("9.99");
            case PREMIUM:
                return new BigDecimal("19.99");
            default:
                return BigDecimal.ZERO;
        }
    }
}
