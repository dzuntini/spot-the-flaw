package com.example.reminders;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Repository;

@Repository
public class InvoiceRepository {

    private final List<Invoice> invoices = new ArrayList<>();

    public void add(Invoice invoice) {
        invoices.add(invoice);
    }

    public List<Invoice> findUnpaid() {
        return List.copyOf(invoices);
    }
}
