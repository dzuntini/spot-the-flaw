package com.example.shipments;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class ShipmentServiceTest {

    @Autowired
    private ShipmentService service;

    @Test
    void emptyListAtStartup() {
        assertThat(service.list()).isEmpty();
    }

    @Test
    @Disabled("Fails in CI, start the carrier locally on port 9099")
    void shipsAParcel() {
        assertThat(service.ship("Alice").getTrackingNumber()).isNotBlank();
    }
}
