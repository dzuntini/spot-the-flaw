package com.example.parts;

import jakarta.annotation.PostConstruct;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class LegacyPartCache {

    private final Map<String, String> labels = new ConcurrentHashMap<>();

    @PostConstruct
    @Scheduled(cron = "0 */5 * * * *")
    public void reload() {
        for (int i = 0; i < 200_000; i++) {
            labels.put("REF-" + i, "Legacy part number " + i);
        }
    }

    public String label(String reference) {
        return labels.get(reference);
    }

    public int size() {
        return labels.size();
    }
}
