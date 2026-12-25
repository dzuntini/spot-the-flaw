package com.example.trips;

import java.math.BigDecimal;

public record TripRequest(String customer, String flight, String hotel, BigDecimal price) {
}
