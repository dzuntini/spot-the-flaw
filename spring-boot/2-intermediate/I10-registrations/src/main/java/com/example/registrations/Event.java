package com.example.registrations;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record Event(String name, LocalDateTime start, BigDecimal price) {
}
