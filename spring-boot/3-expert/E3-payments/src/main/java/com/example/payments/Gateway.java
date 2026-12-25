package com.example.payments;

import java.math.BigDecimal;

public interface Gateway {

    String debit(String card, BigDecimal amount);
}
