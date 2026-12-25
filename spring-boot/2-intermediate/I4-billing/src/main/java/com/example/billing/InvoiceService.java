package com.example.billing;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class InvoiceService {

    @Autowired
    private CustomerService customerService;

    private final Map<String, List<BigDecimal>> unpaid = new ConcurrentHashMap<>();
    private final AtomicInteger number = new AtomicInteger();

    public String createInvoice(String customer, BigDecimal amount) {
        BigDecimal net = customerService.isPreferred(customer)
                ? amount.multiply(new BigDecimal("0.95"))
                : amount;
        unpaid.computeIfAbsent(customer, c -> new ArrayList<>()).add(net);
        customerService.creditPoints(customer, net);
        return "F-" + number.incrementAndGet() + ": " + net.setScale(2, RoundingMode.HALF_UP) + " EUR";
    }

    public int unpaidCount(String customer) {
        return unpaid.getOrDefault(customer, List.of()).size();
    }
}
