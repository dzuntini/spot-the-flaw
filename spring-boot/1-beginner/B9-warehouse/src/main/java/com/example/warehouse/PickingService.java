package com.example.warehouse;

import org.springframework.stereotype.Service;

@Service
public class PickingService {

    private final StockService stockService;

    public PickingService(StockService stockService) {
        this.stockService = stockService;
    }

    public StockService.Movement pick(String sku, int quantity) {
        StockService.Movement movement = stockService.new Movement(sku, -quantity, "Order");
        stockService.apply(movement);
        return movement;
    }
}
