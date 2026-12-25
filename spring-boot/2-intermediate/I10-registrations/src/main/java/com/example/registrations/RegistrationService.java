package com.example.registrations;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import org.springframework.stereotype.Service;

@Service
public class RegistrationService {

    private final List<String> registered = Collections.synchronizedList(new ArrayList<>());
    private final List<String> confirmations = Collections.synchronizedList(new ArrayList<>());

    public BigDecimal register(Event event, String participant) {
        LocalDateTime now = LocalDateTime.now();
        if (now.isAfter(event.start().minusHours(24))) {
            throw new IllegalStateException("Registration closed");
        }
        registered.add(participant);
        CompletableFuture.runAsync(() -> confirmations.add(participant));

        boolean reducedPrice = now.isBefore(event.start().minusDays(30));
        return reducedPrice ? event.price().multiply(new BigDecimal("0.8")) : event.price();
    }

    public List<String> registered() {
        return List.copyOf(registered);
    }

    public List<String> confirmations() {
        return List.copyOf(confirmations);
    }
}
