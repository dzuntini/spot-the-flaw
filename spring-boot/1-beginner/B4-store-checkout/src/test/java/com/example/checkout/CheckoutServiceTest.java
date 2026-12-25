package com.example.checkout;

import static org.assertj.core.api.Assertions.assertThat;

import java.math.BigDecimal;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class CheckoutServiceTest {

    private CheckoutService service;

    @BeforeEach
    void setUp() {
        service = new CheckoutService();
    }

    @Test
    void computesTheTotal() {
        service.open(1);
        service.scan(new Item("Bread", new BigDecimal("1.20")));
        service.scan(new Item("Milk", new BigDecimal("0.95")));

        assertThat(service.receipt()).isEqualTo("Checkout 1 - 2 item(s) - 2.15 EUR");
    }

    @Test
    void reopeningClearsTheReceipt() {
        service.open(1);
        service.scan(new Item("Bread", new BigDecimal("1.20")));
        service.open(1);

        assertThat(service.receipt()).isEqualTo("Checkout 1 - 0 item(s) - 0 EUR");
    }
}
