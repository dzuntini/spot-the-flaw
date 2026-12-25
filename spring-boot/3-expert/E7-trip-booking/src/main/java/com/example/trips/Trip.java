package com.example.trips;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Trip {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String customer;
    private String flightReference;
    private String hotelReference;

    protected Trip() {
    }

    public Trip(String customer) {
        this.customer = customer;
    }

    public void confirm(String flightReference, String hotelReference) {
        this.flightReference = flightReference;
        this.hotelReference = hotelReference;
    }

    public Long getId() { return id; }
    public String getCustomer() { return customer; }
    public String getFlightReference() { return flightReference; }
    public String getHotelReference() { return hotelReference; }
}
