package com.example.trips;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TripService {

    private final TripRepository trips;
    private final Airline airline;
    private final HotelChain hotelChain;
    private final PaymentProvider payments;

    public TripService(TripRepository trips, Airline airline, HotelChain hotelChain, PaymentProvider payments) {
        this.trips = trips;
        this.airline = airline;
        this.hotelChain = hotelChain;
        this.payments = payments;
    }

    @Transactional
    public Long book(TripRequest request) {
        Trip trip = trips.save(new Trip(request.customer()));
        String flightReference = airline.book(request.flight());
        String hotelReference = hotelChain.book(request.hotel());
        payments.charge(request.customer(), request.price());
        trip.confirm(flightReference, hotelReference);
        return trip.getId();
    }
}
