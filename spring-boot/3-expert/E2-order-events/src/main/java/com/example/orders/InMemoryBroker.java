package com.example.orders;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class InMemoryBroker implements Broker {

    private final List<String> messages = Collections.synchronizedList(new ArrayList<>());

    @Override
    public void publish(String topic, String message) {
        messages.add(topic + ":" + message);
    }

    public List<String> messages() {
        return List.copyOf(messages);
    }
}
