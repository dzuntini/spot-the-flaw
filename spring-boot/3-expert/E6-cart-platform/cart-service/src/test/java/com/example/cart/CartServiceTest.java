package com.example.cart;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.util.List;
import org.junit.jupiter.api.Test;

class CartServiceTest {

    private final PricingClient pricing = mock(PricingClient.class);
    private final CartService service = new CartService(pricing);

    @Test
    void addsUpTheLines() {
        when(pricing.price("KEYBOARD", "alice")).thenReturn(new BigDecimal("45.00"));
        when(pricing.price("MOUSE", "alice")).thenReturn(new BigDecimal("18.00"));

        BigDecimal total = service.total("alice", List.of(new CartLine("KEYBOARD", 1), new CartLine("MOUSE", 2)));

        assertThat(total).isEqualByComparingTo("81.00");
    }
}
