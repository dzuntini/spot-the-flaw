package com.example.debits;

import java.time.LocalDate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class MonthlyDirectDebitJob {

    private final SubscriberRepository subscribers;
    private final DirectDebitRepository directDebits;
    private final Bank bank;

    public MonthlyDirectDebitJob(SubscriberRepository subscribers, DirectDebitRepository directDebits, Bank bank) {
        this.subscribers = subscribers;
        this.directDebits = directDebits;
        this.bank = bank;
    }

    @Scheduled(cron = "0 0 2 1 * *")
    @Transactional
    public void run() {
        for (Subscriber subscriber : subscribers.findByActiveTrue()) {
            bank.debit(subscriber.getIban(), subscriber.getAmount());
            directDebits.save(new DirectDebit(subscriber.getId(), subscriber.getAmount(), LocalDate.now()));
        }
    }
}
