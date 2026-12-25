package com.example.budget;

import static org.assertj.core.api.Assertions.assertThat;

import java.math.BigDecimal;
import java.util.List;
import org.junit.jupiter.api.Test;

class BudgetShareServiceTest {

    private final BudgetShareService service = new BudgetShareService();

    @Test
    void computesEachShare() {
        List<BudgetShare> shares = service.shares(List.of(
                new BudgetLine("Rent", new BigDecimal("750")),
                new BudgetLine("Supplies", new BigDecimal("250"))));

        assertThat(shares).containsExactly(
                new BudgetShare("Rent", new BigDecimal("75.00")),
                new BudgetShare("Supplies", new BigDecimal("25.00")));
    }

    @Test
    void acceptsABalanceSheetWithoutLines() {
        assertThat(service.shares(List.of())).isEmpty();
    }
}
