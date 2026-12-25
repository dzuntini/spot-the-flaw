package com.example.rooms;

import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/reservations")
public class ReservationController {

    private final ReservationService service;

    public ReservationController(ReservationService service) {
        this.service = service;
    }

    @PostMapping
    public Object reserve(@RequestBody Reservation request) {
        try {
            return service.reserve(request);
        } catch (Exception e) {
            e.printStackTrace();
            return Map.of("message", "Error: " + e.getMessage());
        }
    }

    @GetMapping("/{id}")
    public Reservation find(@PathVariable Long id) {
        try {
            return service.find(id);
        } catch (Exception e) {
            return null;
        }
    }
}
