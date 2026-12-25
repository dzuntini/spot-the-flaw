package com.example.budget;

import java.math.BigDecimal;

public record BudgetLine(String category, BigDecimal amount) {
}
