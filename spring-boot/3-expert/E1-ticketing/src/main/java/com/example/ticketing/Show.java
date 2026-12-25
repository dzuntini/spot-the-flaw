package com.example.ticketing;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Show {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private int remainingSeats;

    protected Show() {
    }

    public Show(String name, int remainingSeats) {
        this.name = name;
        this.remainingSeats = remainingSeats;
    }

    public void takeSeat() {
        if (remainingSeats <= 0) {
            throw new IllegalStateException("Sold out");
        }
        remainingSeats--;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public int getRemainingSeats() { return remainingSeats; }
}
