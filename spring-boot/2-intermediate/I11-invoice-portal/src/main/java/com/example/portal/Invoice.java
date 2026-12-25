package com.example.portal;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.math.BigDecimal;

@Entity
public class Invoice {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String owner;
    private BigDecimal amount;
    private boolean disputed;

    protected Invoice() {
    }

    public Invoice(String owner, BigDecimal amount) {
        this.owner = owner;
        this.amount = amount;
    }

    public void dispute() {
        disputed = true;
    }

    public Long getId() { return id; }
    public String getOwner() { return owner; }
    public BigDecimal getAmount() { return amount; }
    public boolean isDisputed() { return disputed; }
}
