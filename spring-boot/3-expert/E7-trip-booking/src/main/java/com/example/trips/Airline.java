package com.example.trips;

import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.stereotype.Component;

@Component
public class Airline {

    private final Set<String> bookings = ConcurrentHashMap.newKeySet();

    public String book(String flight) {
        String reference = flight + "-" + UUID.randomUUID();
        bookings.add(reference);
        return reference;
    }

    public void cancel(String reference) {
        bookings.remove(reference);
    }

    public Set<String> bookings() {
        return Set.copyOf(bookings);
    }
}
