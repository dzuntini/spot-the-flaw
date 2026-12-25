package com.example.budget;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class BudgetShareService {

    public List<BudgetShare> shares(List<BudgetLine> lines) {
        BigDecimal total = lines.stream()
                .map(BudgetLine::amount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return lines.stream()
                .map(line -> new BudgetShare(line.category(), percentage(line.amount(), total)))
                .toList();
    }

    private BigDecimal percentage(BigDecimal amount, BigDecimal total) {
        return amount.multiply(BigDecimal.valueOf(100)).divide(total, 2, RoundingMode.HALF_UP);
    }
}
