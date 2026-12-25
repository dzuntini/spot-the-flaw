package com.example.debits;

import java.math.BigDecimal;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class Bank {

    private static final Logger log = LoggerFactory.getLogger(Bank.class);

    public void debit(String iban, BigDecimal amount) {
        if (iban == null || iban.isBlank()) {
            throw new IllegalArgumentException("Invalid IBAN");
        }
        log.info("Debiting {} EUR from {}", amount, iban);
    }
}
