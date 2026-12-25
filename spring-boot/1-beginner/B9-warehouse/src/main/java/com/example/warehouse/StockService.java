package com.example.warehouse;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.stereotype.Service;

@Service
public class StockService {

    private final Map<String, Integer> quantities = new ConcurrentHashMap<>();
    private final List<Movement> history = Collections.synchronizedList(new ArrayList<>());

    public void apply(Movement movement) {
        quantities.merge(movement.sku, movement.quantity, Integer::sum);
        history.add(movement);
    }

    public int quantity(String sku) {
        return quantities.getOrDefault(sku, 0);
    }

    public List<Movement> history() {
        return List.copyOf(history);
    }

    public class Movement {

        public String sku;
        public int quantity;
        public String reason;

        public Movement(String sku, int quantity, String reason) {
            this.sku = sku;
            this.quantity = quantity;
            this.reason = reason;
        }

        public boolean isIncoming() {
            return quantity > 0;
        }
    }
}
