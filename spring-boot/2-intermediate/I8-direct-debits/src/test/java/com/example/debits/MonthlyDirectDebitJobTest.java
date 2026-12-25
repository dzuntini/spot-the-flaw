package com.example.debits;

import static org.assertj.core.api.Assertions.assertThat;

import java.math.BigDecimal;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class MonthlyDirectDebitJobTest {

    @Autowired
    private MonthlyDirectDebitJob job;
    @Autowired
    private SubscriberRepository subscribers;
    @Autowired
    private DirectDebitRepository directDebits;

    @Test
    void debitsEveryActiveSubscriber() {
        subscribers.save(new Subscriber("FR01", new BigDecimal("9.99")));
        subscribers.save(new Subscriber("FR02", new BigDecimal("19.99")));

        job.run();

        assertThat(directDebits.findAll()).hasSize(2);
    }
}
