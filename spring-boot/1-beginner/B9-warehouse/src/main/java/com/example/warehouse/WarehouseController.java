package com.example.warehouse;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/warehouse")
public class WarehouseController {

    private final StockService stockService;
    private final ReceivingService receivingService;
    private final PickingService pickingService;
    private final InventoryReport report;

    public WarehouseController(StockService stockService, ReceivingService receivingService,
                               PickingService pickingService, InventoryReport report) {
        this.stockService = stockService;
        this.receivingService = receivingService;
        this.pickingService = pickingService;
        this.report = report;
    }

    @PostMapping("/deliveries")
    public StockService.Movement receive(@RequestParam String sku, @RequestParam int quantity) {
        return receivingService.receive(sku, quantity);
    }

    @PostMapping("/pickings")
    public StockService.Movement pick(@RequestParam String sku, @RequestParam int quantity) {
        return pickingService.pick(sku, quantity);
    }

    @GetMapping("/report")
    public String report() {
        return report.print(stockService.history());
    }
}
