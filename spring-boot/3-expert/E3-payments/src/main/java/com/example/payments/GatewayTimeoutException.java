package com.example.payments;

public class GatewayTimeoutException extends RuntimeException {

    public GatewayTimeoutException() {
        super("No response from the gateway");
    }
}
