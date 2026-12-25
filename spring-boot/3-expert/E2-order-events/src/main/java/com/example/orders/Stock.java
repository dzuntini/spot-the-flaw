package com.example.orders;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Stock {

    @Id
    private String item;
    private int available;

    protected Stock() {
    }

    public Stock(String item, int available) {
        this.item = item;
        this.available = available;
    }

    public void reserve(int quantity) {
        if (quantity > available) {
            throw new IllegalStateException("Insufficient stock");
        }
        available -= quantity;
    }

    public int getAvailable() { return available; }
}
