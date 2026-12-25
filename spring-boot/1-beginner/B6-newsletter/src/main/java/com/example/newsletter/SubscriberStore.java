package com.example.newsletter;

import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.stereotype.Repository;

@Repository
public class SubscriberStore {

    private final Set<String> emails = ConcurrentHashMap.newKeySet();

    public void add(String email) {
        emails.add(email);
    }

    public List<String> all() {
        return emails.stream().sorted().toList();
    }
}
