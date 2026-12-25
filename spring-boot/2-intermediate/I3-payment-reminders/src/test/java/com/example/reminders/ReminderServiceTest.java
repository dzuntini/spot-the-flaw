package com.example.reminders;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class ReminderServiceTest {

    @Mock
    private InvoiceRepository invoices;
    @Mock
    private PenaltyCalculator calculator;
    @Mock
    private MailSender mail;
    @Mock
    private Invoice invoice;
    @InjectMocks
    private ReminderService service;

    @Test
    void sendsRemindersForOverdueInvoices() {
        when(invoices.findUnpaid()).thenReturn(List.of(invoice));
        when(invoice.isOverdue(any())).thenReturn(true);
        when(invoice.getCustomer()).thenReturn("customer@example.com");
        when(calculator.calculate(invoice)).thenReturn(BigDecimal.TEN);

        service.sendReminders(LocalDate.now());

        verify(invoices, times(1)).findUnpaid();
        verify(invoice, times(1)).isOverdue(any());
        verify(calculator, times(1)).calculate(invoice);
        verify(mail, times(1)).send(eq("customer@example.com"), anyString());
    }
}
