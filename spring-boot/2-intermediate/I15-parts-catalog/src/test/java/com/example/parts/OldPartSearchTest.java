package com.example.parts;

import static org.assertj.core.api.Assertions.assertThat;

import java.math.BigDecimal;
import java.util.List;
import org.junit.jupiter.api.Test;

class OldPartSearchTest {

    @Test
    void searchesByPrefix() {
        List<Part> parts = List.of(new Part("BR-100", "Brake pad", BigDecimal.TEN));

        assertThat(new OldPartSearch().search(parts, "BR")).hasSize(1);
    }
}
