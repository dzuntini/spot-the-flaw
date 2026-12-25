package com.example.rooms;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import org.springframework.stereotype.Service;

@Service
public class ReservationService {

    private final Map<Long, Reservation> reservations = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong();

    public synchronized Reservation reserve(Reservation request) {
        if (request.room().isBlank()) {
            throw new IllegalArgumentException("Room is required");
        }
        boolean taken = reservations.values().stream()
                .anyMatch(r -> r.room().equals(request.room()) && r.day().equals(request.day()));
        if (taken) {
            throw new IllegalStateException("Room already booked");
        }
        Reservation reservation = new Reservation(
                sequence.incrementAndGet(), request.room(), request.day(), request.organizer());
        reservations.put(reservation.id(), reservation);
        return reservation;
    }

    public Reservation find(Long id) {
        return reservations.get(id);
    }
}
