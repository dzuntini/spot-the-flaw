package com.example.warehouse;

import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class InventoryReport {

    public String print(List<StockService.Movement> movements) {
        StringBuilder report = new StringBuilder();
        for (StockService.Movement movement : movements) {
            report.append(movement.isIncoming() ? "IN  " : "OUT ")
                    .append(movement.sku).append(' ')
                    .append(Math.abs(movement.quantity)).append('\n');
        }
        return report.toString();
    }
}
