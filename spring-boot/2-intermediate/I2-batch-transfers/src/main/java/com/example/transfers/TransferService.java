package com.example.transfers;

import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TransferService {

    private static final Logger log = LoggerFactory.getLogger(TransferService.class);

    private final AccountRepository accounts;

    public TransferService(AccountRepository accounts) {
        this.accounts = accounts;
    }

    public BatchReport processBatch(List<TransferOrder> orders) {
        int successes = 0;
        int failures = 0;
        for (TransferOrder order : orders) {
            try {
                transfer(order);
                successes++;
            } catch (TransferException e) {
                log.warn("Transfer rejected: {}", e.getMessage());
                failures++;
            }
        }
        return new BatchReport(successes, failures);
    }

    @Transactional
    public void transfer(TransferOrder order) throws TransferException {
        Account source = accounts.findById(order.source())
                .orElseThrow(() -> new TransferException("Unknown source account"));
        source.debit(order.amount());
        accounts.save(source);

        Account destination = accounts.findById(order.destination())
                .orElseThrow(() -> new TransferException("Unknown destination account"));
        destination.credit(order.amount());
        accounts.save(destination);
    }
}
