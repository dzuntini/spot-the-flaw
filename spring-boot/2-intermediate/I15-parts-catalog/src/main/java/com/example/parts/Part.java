package com.example.parts;

import java.math.BigDecimal;

public record Part(String reference, String label, BigDecimal price) {
}
