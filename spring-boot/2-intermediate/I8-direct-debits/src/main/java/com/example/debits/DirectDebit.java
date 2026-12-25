package com.example.debits;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
public class DirectDebit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long subscriberId;
    private BigDecimal amount;
    private LocalDate debitDate;

    protected DirectDebit() {
    }

    public DirectDebit(Long subscriberId, BigDecimal amount, LocalDate debitDate) {
        this.subscriberId = subscriberId;
        this.amount = amount;
        this.debitDate = debitDate;
    }

    public Long getSubscriberId() { return subscriberId; }
    public BigDecimal getAmount() { return amount; }
    public LocalDate getDebitDate() { return debitDate; }
}
