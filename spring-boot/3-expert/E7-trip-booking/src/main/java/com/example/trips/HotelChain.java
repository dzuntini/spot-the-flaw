package com.example.trips;

import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.stereotype.Component;

@Component
public class HotelChain {

    private final Set<String> bookings = ConcurrentHashMap.newKeySet();

    public String book(String hotel) {
        String reference = hotel + "-" + UUID.randomUUID();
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
