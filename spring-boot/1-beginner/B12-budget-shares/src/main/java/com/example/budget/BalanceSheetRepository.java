package com.example.budget;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.stereotype.Repository;

@Repository
public class BalanceSheetRepository {

    private static final List<String> CATEGORIES = List.of("Rent", "Salaries", "Supplies");

    private final Map<Integer, List<BudgetLine>> balanceSheets = new ConcurrentHashMap<>();

    public BalanceSheetRepository() {
        balanceSheets.put(2026, List.of(
                new BudgetLine("Rent", new BigDecimal("5000")),
                new BudgetLine("Salaries", new BigDecimal("4000")),
                new BudgetLine("Supplies", new BigDecimal("1000"))));
        open(2027);
    }

    public void open(int year) {
        balanceSheets.put(year, CATEGORIES.stream()
                .map(category -> new BudgetLine(category, BigDecimal.ZERO))
                .toList());
    }

    public List<BudgetLine> lines(int year) {
        return balanceSheets.getOrDefault(year, List.of());
    }
}
