package com.example.payments;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import org.junit.jupiter.api.Test;

class PaymentServiceTest {

    private final Gateway gateway = mock(Gateway.class);
    private final PaymentService service = new PaymentService(gateway);

    @Test
    void retriesWhenTheGatewayDoesNotRespond() {
        when(gateway.debit("C1", BigDecimal.TEN))
                .thenThrow(new GatewayTimeoutException())
                .thenReturn("REF-1");

        assertThat(service.pay("CMD-1", "C1", BigDecimal.TEN)).isEqualTo("REF-1");
        verify(gateway, times(2)).debit("C1", BigDecimal.TEN);
    }

    @Test
    void declinesAfterThreeFailures() {
        when(gateway.debit("C1", BigDecimal.TEN)).thenThrow(new GatewayTimeoutException());

        assertThatThrownBy(() -> service.pay("CMD-1", "C1", BigDecimal.TEN))
                .hasMessageStartingWith("Payment declined");
    }
}
