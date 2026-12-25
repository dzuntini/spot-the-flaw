package com.example.transfers;

import static org.assertj.core.api.Assertions.assertThat;

import java.math.BigDecimal;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class TransferServiceTest {

    @Autowired
    private TransferService service;
    @Autowired
    private AccountRepository accounts;

    @BeforeEach
    void setUp() {
        accounts.save(new Account("FR01", new BigDecimal("100")));
        accounts.save(new Account("FR02", new BigDecimal("0")));
    }

    @Test
    void transfersBetweenAccounts() throws Exception {
        service.transfer(new TransferOrder("FR01", "FR02", new BigDecimal("40")));

        assertThat(accounts.findById("FR01").orElseThrow().getBalance()).isEqualByComparingTo("60");
        assertThat(accounts.findById("FR02").orElseThrow().getBalance()).isEqualByComparingTo("40");
    }

    @Test
    void countsBatchFailures() {
        BatchReport report = service.processBatch(List.of(
                new TransferOrder("FR01", "FR02", new BigDecimal("10")),
                new TransferOrder("FR01", "UNKNOWN", new BigDecimal("10"))));

        assertThat(report).isEqualTo(new BatchReport(1, 1));
    }
}
