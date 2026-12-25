package com.example.appointments;

import java.time.LocalDate;

public record AppointmentRequest(String patient, String socialSecurityNumber, String email, String doctor,
                                 LocalDate day, String reason) {
}
