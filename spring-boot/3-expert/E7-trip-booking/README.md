# E7 - Trip booking

Books a flight and a hotel with two partners, then charges the customer.

**What the team says**: "`book()` is `@Transactional`: if the payment fails, everything is cancelled."
At the end of the month, the airline bills us for seats that nobody ever used.

Your turn: what does the rollback really cancel? And what if the cancellation itself fails?

*The partners are simulated in memory; treat them as remote APIs. Payments above 5,000 are declined.*
