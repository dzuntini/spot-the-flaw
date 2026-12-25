package com.example.catalog;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class PriceServiceTest {

    @Mock
    private ProductRepository products;
    @InjectMocks
    private PriceService service;

    @Test
    void convertsToTheCurrency() {
        when(products.findById(1L)).thenReturn(Optional.of(new Product("Book", new BigDecimal("10"))));

        assertThat(service.price(1L, "USD")).isEqualByComparingTo("11.00");
        assertThat(service.price(1L, "JPY")).isEqualByComparingTo("1600.00");
    }

    @Test
    void updatesThePrice() {
        when(products.findById(1L)).thenReturn(Optional.of(new Product("Book", new BigDecimal("10"))));

        service.updatePrice(1L, new BigDecimal("8"));

        assertThat(service.price(1L, "EUR")).isEqualByComparingTo("8.00");
    }
}
