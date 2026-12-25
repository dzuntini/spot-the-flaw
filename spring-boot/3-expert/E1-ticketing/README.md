# E1 - Ticketing

Sells tickets for shows with a limited number of seats.

**What the team says**: "We oversold our first big concert. We added `synchronized` and `@Transactional`, so it's
fixed." At the next concert: 212 tickets sold for 200 seats, with a single server.

Your turn: why does the lock not protect anything, even on a single instance?
