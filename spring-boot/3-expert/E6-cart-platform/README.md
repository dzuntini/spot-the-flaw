# E6 - Cart platform

Computes the total of a cart. A team of three people maintains three services:
`cart-service` (8080) calls `pricing-service` (8081), which calls `customer-service` (8082).

**What the team says**: "We went straight to microservices so that we'd be ready to scale." There are 200 orders a day.
Showing a 30-line cart takes several seconds, every feature needs three releases in the right order, and when
`customer-service` restarts, nobody can see their cart.

Your turn: count the network calls for a 30-line cart. What did the split bring, and what does it cost?
Would you improve the calls, or reconsider the split?
