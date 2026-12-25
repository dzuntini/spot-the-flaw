package com.example.payments;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.stereotype.Component;

@Component
public class SimulatedGateway implements Gateway {

    private final List<String> debits = Collections.synchronizedList(new ArrayList<>());
    private final Set<String> seenCards = ConcurrentHashMap.newKeySet();

    @Override
    public String debit(String card, BigDecimal amount) {
        debits.add(card + ":" + amount);
        if (card.startsWith("SLOW") && seenCards.add(card)) {
            throw new GatewayTimeoutException();
        }
        return UUID.randomUUID().toString();
    }

    public List<String> debits() {
        return List.copyOf(debits);
    }
}
