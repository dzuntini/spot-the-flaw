package com.example.warehouse;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class StockServiceTest {

    @Test
    void updatesTheQuantity() {
        StockService stockService = new StockService();

        new ReceivingService(stockService).receive("MOUSE", 5);
        new PickingService(stockService).pick("MOUSE", 2);

        assertThat(stockService.quantity("MOUSE")).isEqualTo(3);
    }
}
