package com.example.reminders;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Invoice {

    private final String customer;
    private final BigDecimal amount;
    private final LocalDate dueDate;

    public Invoice(String customer, BigDecimal amount, LocalDate dueDate) {
        this.customer = customer;
        this.amount = amount;
        this.dueDate = dueDate;
    }

    public boolean isOverdue(LocalDate day) {
        return dueDate.isAfter(day);
    }

    public String getCustomer() { return customer; }
    public BigDecimal getAmount() { return amount; }
    public LocalDate getDueDate() { return dueDate; }
}
