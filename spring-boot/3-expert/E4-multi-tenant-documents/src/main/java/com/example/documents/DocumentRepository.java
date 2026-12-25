package com.example.documents;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.stereotype.Repository;

@Repository
public class DocumentRepository {

    private final Map<String, List<String>> documents = new ConcurrentHashMap<>();

    public void add(String title) {
        documents.computeIfAbsent(TenantContext.current(), t -> Collections.synchronizedList(new ArrayList<>()))
                .add(title);
    }

    public List<String> list() {
        return List.copyOf(documents.getOrDefault(TenantContext.current(), List.of()));
    }
}
