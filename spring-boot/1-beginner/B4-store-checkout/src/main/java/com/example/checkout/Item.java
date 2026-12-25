package com.example.checkout;

import java.math.BigDecimal;

public record Item(String label, BigDecimal price) {
}
