package com.example.rooms;

import java.time.LocalDate;

public record Reservation(Long id, String room, LocalDate day, String organizer) {
}
