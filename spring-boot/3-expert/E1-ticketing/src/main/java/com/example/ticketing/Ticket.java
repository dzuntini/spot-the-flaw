package com.example.ticketing;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Ticket {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long showId;
    private String buyer;

    protected Ticket() {
    }

    public Ticket(Long showId, String buyer) {
        this.showId = showId;
        this.buyer = buyer;
    }

    public Long getId() { return id; }
    public Long getShowId() { return showId; }
    public String getBuyer() { return buyer; }
}
