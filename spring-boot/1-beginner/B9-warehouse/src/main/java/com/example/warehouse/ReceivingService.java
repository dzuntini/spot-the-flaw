package com.example.warehouse;

import org.springframework.stereotype.Service;

@Service
public class ReceivingService {

    private final StockService stockService;

    public ReceivingService(StockService stockService) {
        this.stockService = stockService;
    }

    public StockService.Movement receive(String sku, int quantity) {
        StockService.Movement movement = stockService.new Movement(sku, quantity, "Delivery");
        stockService.apply(movement);
        return movement;
    }
}
