package com.example.parts;

import static org.assertj.core.api.Assertions.assertThat;

import java.math.BigDecimal;
import org.junit.jupiter.api.Test;

class LegacyPriceCalculatorTest {

    @Test
    void addsTheMargin() {
        assertThat(new LegacyPriceCalculator().withMargin(new BigDecimal("10"))).isEqualByComparingTo("13.50");
    }
}
