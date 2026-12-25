package com.example.catalog;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.math.BigDecimal;

@Entity
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private BigDecimal priceInEuros;

    protected Product() {
    }

    public Product(String name, BigDecimal priceInEuros) {
        this.name = name;
        this.priceInEuros = priceInEuros;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public BigDecimal getPriceInEuros() { return priceInEuros; }
    public void setPriceInEuros(BigDecimal priceInEuros) { this.priceInEuros = priceInEuros; }
}
