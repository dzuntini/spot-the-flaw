package com.example.billing;

import java.math.BigDecimal;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CustomerService {

    @Autowired
    private OrderService orderService;
    @Autowired
    private InvoiceService invoiceService;

    private final Map<String, Integer> points = new ConcurrentHashMap<>();

    public boolean isPreferred(String customer) {
        return orderService.totalPurchases(customer).compareTo(new BigDecimal("1000")) > 0;
    }

    public boolean isBlocked(String customer) {
        return invoiceService.unpaidCount(customer) >= 3;
    }

    public void creditPoints(String customer, BigDecimal amount) {
        points.merge(customer, amount.intValue() / 10, Integer::sum);
    }

    public int points(String customer) {
        return points.getOrDefault(customer, 0);
    }
}
