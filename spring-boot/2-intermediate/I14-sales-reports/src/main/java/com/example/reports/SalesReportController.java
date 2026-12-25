package com.example.reports;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/reports")
public class SalesReportController {

    private final SalesReportRepository repository;

    public SalesReportController(SalesReportRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/sales")
    public SalesReport sales() {
        return new SalesReport(repository.numberOfSales(), repository.revenueBeforeTax(), repository.bestAgency());
    }
}
