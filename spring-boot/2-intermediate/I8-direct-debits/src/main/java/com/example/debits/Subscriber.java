package com.example.debits;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.math.BigDecimal;

@Entity
public class Subscriber {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String iban;
    private BigDecimal amount;
    private boolean active = true;

    protected Subscriber() {
    }

    public Subscriber(String iban, BigDecimal amount) {
        this.iban = iban;
        this.amount = amount;
    }

    public Long getId() { return id; }
    public String getIban() { return iban; }
    public BigDecimal getAmount() { return amount; }
    public boolean isActive() { return active; }
}
