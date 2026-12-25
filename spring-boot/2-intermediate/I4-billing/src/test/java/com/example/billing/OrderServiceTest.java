package com.example.billing;

import static org.assertj.core.api.Assertions.assertThat;

import java.math.BigDecimal;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class OrderServiceTest {

    @Autowired
    private OrderService orderService;
    @Autowired
    private CustomerService customerService;

    @Test
    void confirmingInvoicesAndCreditsPoints() {
        String invoice = orderService.confirm("alice", new BigDecimal("200"));

        assertThat(invoice).endsWith("200.00 EUR");
        assertThat(customerService.points("alice")).isEqualTo(20);
    }
}
