package com.example.promo;

import static org.assertj.core.api.Assertions.assertThat;

import java.math.BigDecimal;
import org.junit.jupiter.api.Test;

class DiscountServiceTest {

    private final DiscountService service = new DiscountService();

    @Test
    void appliesTheDiscount() {
        assertThat(service.apply(new BigDecimal("100"), "SALE")).isEqualByComparingTo("70");
    }

    @Test
    void unknownCode_returnsZero() {
        assertThat(service.apply(new BigDecimal("100"), "DOESNOTEXIST")).isEqualByComparingTo("0");
    }

    @Test
    void negativePrice_returnsZero() {
        assertThat(service.apply(new BigDecimal("-5"), "SALE")).isEqualByComparingTo("0");
    }

    @Test
    void nullPrice_doesNotCrash() {
        assertThat(service.apply(null, "SALE")).isEqualByComparingTo("0");
    }

    @Test
    void computesTheInstallment() {
        assertThat(service.installment(new BigDecimal("300"), 3)).isEqualByComparingTo("100");
    }

    @Test
    void zeroMonths_returnsMinusOne() {
        assertThat(service.installment(new BigDecimal("300"), 0)).isEqualByComparingTo("-1");
    }
}
