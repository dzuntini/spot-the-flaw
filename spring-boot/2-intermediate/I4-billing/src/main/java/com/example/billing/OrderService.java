package com.example.billing;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    @Autowired
    private InvoiceService invoiceService;
    @Autowired
    private CustomerService customerService;

    private final Map<String, List<BigDecimal>> ordersByCustomer = new ConcurrentHashMap<>();

    public String confirm(String customer, BigDecimal amount) {
        if (customerService.isBlocked(customer)) {
            throw new IllegalStateException("Customer blocked");
        }
        ordersByCustomer.computeIfAbsent(customer, c -> new ArrayList<>()).add(amount);
        return invoiceService.createInvoice(customer, amount);
    }

    public BigDecimal totalPurchases(String customer) {
        return ordersByCustomer.getOrDefault(customer, List.of()).stream()
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
