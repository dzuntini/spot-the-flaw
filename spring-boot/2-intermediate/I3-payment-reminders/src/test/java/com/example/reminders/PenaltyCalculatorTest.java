package com.example.reminders;

import static org.assertj.core.api.Assertions.assertThat;

import java.math.BigDecimal;
import java.time.LocalDate;
import org.junit.jupiter.api.Test;

class PenaltyCalculatorTest {

    @Test
    void computesAPenalty() {
        Invoice invoice = new Invoice("customer@example.com", new BigDecimal("100"), LocalDate.now());

        assertThat(new PenaltyCalculator().calculate(invoice)).isNotNull();
    }
}
