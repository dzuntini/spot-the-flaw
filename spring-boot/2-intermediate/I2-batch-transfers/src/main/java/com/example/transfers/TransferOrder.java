package com.example.transfers;

import java.math.BigDecimal;

public record TransferOrder(String source, String destination, BigDecimal amount) {
}
