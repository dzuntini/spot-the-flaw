package com.example.warehouse;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

class InventoryReportTest {

    @Test
    void printsMovements() {
        StockService stockService = new StockService();
        List<StockService.Movement> movements = List.of(
                stockService.new Movement("KEYBOARD", 10, "Delivery"),
                stockService.new Movement("KEYBOARD", -2, "Order"));

        assertThat(new InventoryReport().print(movements)).isEqualTo("IN  KEYBOARD 10\nOUT KEYBOARD 2\n");
    }
}
