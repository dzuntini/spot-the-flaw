package com.example.budget;

import java.math.BigDecimal;

public record BudgetShare(String category, BigDecimal percentage) {
}
