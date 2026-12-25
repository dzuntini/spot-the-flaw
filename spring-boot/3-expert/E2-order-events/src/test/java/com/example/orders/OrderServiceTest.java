package com.example.orders;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class OrderServiceTest {

    @Autowired
    private OrderService service;
    @Autowired
    private OrderRepository orders;
    @Autowired
    private StockRepository stocks;
    @Autowired
    private InMemoryBroker broker;

    @BeforeEach
    void setUp() {
        orders.deleteAll();
        stocks.save(new Stock("KEYBOARD", 5));
    }

    @Test
    void publishesAMessageOnCreation() {
        Long id = service.place("KEYBOARD", 2);

        assertThat(broker.messages()).contains("OrderCreated:" + id + ";KEYBOARD;2");
    }

    @Test
    void rollsBackTheOrderWhenStockIsShort() {
        assertThatThrownBy(() -> service.place("KEYBOARD", 50)).hasMessage("Insufficient stock");

        assertThat(orders.findAll()).isEmpty();
    }
}
