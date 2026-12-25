# E6 - cart-platform

**Flaw**: a simple calculation is spread over three services that call each other in a chain, for a small team and 200 orders a day. It is a *distributed monolith*: the constraints of microservices without their independence.

**Consequence**
- A 30-line cart makes 30 calls to `pricing-service`, each of which calls `customer-service` again: 60 calls, to read the same customer 30 times.
- If one service is down, the cart is down. With three services at 99.5%, availability falls to about 98.5%.
- No timeout is set.
- Every feature needs several coordinated releases.

**Why the tests are green**: each service is tested alone, with its neighbor mocked. Nobody tests or measures the whole chain.

**Fix, two levels**
1. **Improve the calls**: a single request for all the lines, the customer tier read once and passed on, timeouts, and a fallback (standard price if the tier is unavailable).
2. **Reconsider the split**: for this team and this load, a single modular application is the best starting point. Keep three modules with clear interfaces, checked by Spring Modulith or ArchUnit, and extract a service when a real need appears.

**Traps**: adding a cache and a circuit breaker without questioning the split; or merging everything without keeping the boundaries.

**To discuss**: what would be a good reason to split? Independent teams, very different loads, or strong isolation requirements.
