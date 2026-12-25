package com.example.reports;

import java.math.BigDecimal;

public record SalesReport(int numberOfSales, BigDecimal revenueBeforeTax, Integer bestAgency) {
}
