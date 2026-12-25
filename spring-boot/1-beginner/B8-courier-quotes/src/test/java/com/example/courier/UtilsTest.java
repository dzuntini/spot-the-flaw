package com.example.courier;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class UtilsTest {

    @Test
    void calc() {
        assertThat(Utils.calc(2, 1, false)).isEqualTo(5.88);
        assertThat(Utils.calc(2, 3, false)).isEqualTo(13.82);
        assertThat(Utils.calc(40, 1, false)).isEqualTo(-1);
    }

    @Test
    void label() {
        assertThat(Utils.label(1)).isEqualTo("Standard");
        assertThat(Utils.label(3)).isEqualTo("Express");
    }
}
