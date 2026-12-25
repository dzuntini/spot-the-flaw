package com.example.reports;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class SalesReportTest {

    @Autowired
    private SalesReportController controller;

    @Test
    void computesTheReport() {
        SalesReport report = controller.sales();

        assertThat(report.numberOfSales()).isEqualTo(2);
        assertThat(report.revenueBeforeTax()).isEqualByComparingTo("300.00");
        assertThat(report.bestAgency()).isEqualTo(2);
    }
}
