package com.example.reminders;

import java.math.BigDecimal;
import java.time.LocalDate;
import org.springframework.stereotype.Service;

@Service
public class ReminderService {

    private final InvoiceRepository invoices;
    private final PenaltyCalculator calculator;
    private final MailSender mail;

    public ReminderService(InvoiceRepository invoices, PenaltyCalculator calculator, MailSender mail) {
        this.invoices = invoices;
        this.calculator = calculator;
        this.mail = mail;
    }

    public void sendReminders(LocalDate day) {
        for (Invoice invoice : invoices.findUnpaid()) {
            if (invoice.isOverdue(day)) {
                BigDecimal penalty = calculator.calculate(invoice);
                mail.send(invoice.getCustomer(),
                        "Invoice overdue. 10% penalty: " + penalty + " EUR");
            }
        }
    }
}
