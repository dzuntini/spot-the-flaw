package com.example.ticketing;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class TicketingServiceTest {

    @Autowired
    private TicketingService service;
    @Autowired
    private ShowRepository shows;

    @Test
    void refusesSaleWhenSoldOut() {
        Long id = shows.save(new Show("Concert", 2)).getId();

        service.buy(id, "Alice");
        service.buy(id, "Bob");

        assertThatThrownBy(() -> service.buy(id, "Chloé"))
                .isInstanceOf(IllegalStateException.class)
                .hasMessage("Sold out");
        assertThat(shows.findById(id).orElseThrow().getRemainingSeats()).isZero();
    }
}
