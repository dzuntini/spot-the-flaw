package com.example.appointments;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class AppointmentService {

    private static final Logger log = LoggerFactory.getLogger(AppointmentService.class);

    private final Map<String, AppointmentRequest> appointments = new ConcurrentHashMap<>();

    public String book(AppointmentRequest request) {
        log.info("Booking {}", request);
        String slot = request.doctor() + "@" + request.day();
        AppointmentRequest existing = appointments.putIfAbsent(slot, request);
        if (existing != null) {
            log.warn("Slot already taken by {}", existing);
            throw new IllegalStateException("Slot already taken by " + existing.patient());
        }
        return slot;
    }
}
