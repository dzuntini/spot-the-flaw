package com.example.budget;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/balance-sheets/{year}/shares")
public class BudgetShareController {

    private final BalanceSheetRepository balanceSheets;
    private final BudgetShareService service;

    public BudgetShareController(BalanceSheetRepository balanceSheets, BudgetShareService service) {
        this.balanceSheets = balanceSheets;
        this.service = service;
    }

    @GetMapping
    public List<BudgetShare> shares(@PathVariable int year) {
        return service.shares(balanceSheets.lines(year));
    }
}
