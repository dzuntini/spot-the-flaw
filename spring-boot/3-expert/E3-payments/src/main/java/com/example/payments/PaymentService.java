package com.example.payments;

import java.math.BigDecimal;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    private static final Logger log = LoggerFactory.getLogger(PaymentService.class);
    private static final int MAX_ATTEMPTS = 3;

    private final Gateway gateway;

    public PaymentService(Gateway gateway) {
        this.gateway = gateway;
    }

    public String pay(String order, String card, BigDecimal amount) {
        for (int attempt = 1; attempt <= MAX_ATTEMPTS; attempt++) {
            try {
                return gateway.debit(card, amount);
            } catch (GatewayTimeoutException e) {
                log.warn("Order {}: attempt {} got no response", order, attempt);
            }
        }
        throw new IllegalStateException("Payment declined for order " + order);
    }
}
