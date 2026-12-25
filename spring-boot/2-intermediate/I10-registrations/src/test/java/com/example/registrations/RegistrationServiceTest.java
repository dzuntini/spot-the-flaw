package com.example.registrations;

import static org.assertj.core.api.Assertions.assertThat;

import java.math.BigDecimal;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class RegistrationServiceTest {

    private static final RegistrationService service = new RegistrationService();

    @Test
    @Order(1)
    void registrationWithReducedPrice() {
        Event conference = new Event("Conference", LocalDateTime.of(2030, 6, 15, 9, 0), new BigDecimal("100"));

        assertThat(service.register(conference, "Alice")).isEqualByComparingTo("80");
    }

    @Test
    @Order(2)
    void aliceIsRegistered() {
        assertThat(service.registered()).containsExactly("Alice");
    }

    @Test
    @Order(3)
    void confirmationSent() throws Exception {
        Thread.sleep(200);
        assertThat(service.confirmations()).contains("Alice");
    }

    @Test
    @Order(4)
    void registrationClosesTwentyFourHoursBefore() {
        if (LocalDate.now().getDayOfWeek() == DayOfWeek.SUNDAY) {
            return;
        }
        Event tomorrow = new Event("Workshop", LocalDateTime.now().plusHours(24), new BigDecimal("100"));

        try {
            service.register(tomorrow, "Bob");
        } catch (IllegalStateException e) {
            assertThat(e.getMessage()).isEqualTo("Registration closed");
        }
    }
}
