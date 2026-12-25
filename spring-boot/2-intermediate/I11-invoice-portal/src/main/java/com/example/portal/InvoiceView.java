package com.example.portal;

import java.math.BigDecimal;

public record InvoiceView(Long id, BigDecimal amount, boolean disputed) {

    static InvoiceView of(Invoice invoice) {
        return new InvoiceView(invoice.getId(), invoice.getAmount(), invoice.isDisputed());
    }
}
