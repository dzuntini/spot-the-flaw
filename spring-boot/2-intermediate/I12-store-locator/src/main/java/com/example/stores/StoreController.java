package com.example.stores;

import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/stores")
public class StoreController {

    private static final List<StoreResponse> STORES = List.of(
            new StoreResponse(1, "Paris Opera", "Paris", new Contact("+33100000001"), StoreStatus.OPEN),
            new StoreResponse(2, "Lyon Centre", "Lyon", new Contact("+33400000002"), StoreStatus.CLOSED));

    @GetMapping
    public List<StoreResponse> list() {
        return STORES;
    }

    @GetMapping("/{id}")
    public ResponseEntity<StoreResponse> find(@PathVariable int id) {
        return ResponseEntity.of(STORES.stream().filter(store -> store.id() == id).findFirst());
    }
}
