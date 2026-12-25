package com.example.support;

import org.springframework.stereotype.Service;

@Service
public class SupportTicketService {

    private final SupportTicketRepository repository;

    public SupportTicketService(SupportTicketRepository repository) {
        this.repository = repository;
    }

    public SupportTicket open(SupportTicket ticket) {
        return repository.save(ticket);
    }
}
