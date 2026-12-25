package com.example.ticketing;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TicketingService {

    private final ShowRepository shows;
    private final TicketRepository tickets;

    public TicketingService(ShowRepository shows, TicketRepository tickets) {
        this.shows = shows;
        this.tickets = tickets;
    }

    @Transactional
    public synchronized Ticket buy(Long showId, String buyer) {
        Show show = shows.findById(showId).orElseThrow();
        show.takeSeat();
        return tickets.save(new Ticket(showId, buyer));
    }
}
