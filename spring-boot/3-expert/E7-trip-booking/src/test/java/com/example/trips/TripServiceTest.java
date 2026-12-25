package com.example.trips;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.math.BigDecimal;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class TripServiceTest {

    @Autowired
    private TripService service;
    @Autowired
    private TripRepository trips;

    @BeforeEach
    void setUp() {
        trips.deleteAll();
    }

    @Test
    void booksATrip() {
        Long id = service.book(new TripRequest("alice", "AF123", "RITZ", new BigDecimal("900")));

        assertThat(trips.findById(id).orElseThrow().getFlightReference()).startsWith("AF123");
    }

    @Test
    void cancelsEverythingWhenThePaymentIsDeclined() {
        assertThatThrownBy(() -> service.book(new TripRequest("bob", "AF123", "RITZ", new BigDecimal("9000"))))
                .hasMessage("Payment declined");

        assertThat(trips.findAll()).isEmpty();
    }
}
