# Spring Boot: solutions to the 35 cases

⚠️ Spoilers: try the exercise first. Each solution is one possible answer, meant to start a discussion.

| # | Case | Main flaw | Topic |
|---|---|---|---|
| **Beginner** | | | |
| B1 | [online-shop](1-beginner/B1-online-shop.md) | Business logic in the controller, and duplicated | Architecture |
| B2 | [promo-codes](1-beginner/B2-promo-codes.md) | Tests that lock in wrong behavior | Testing |
| B3 | [user-directory](1-beginner/B3-user-directory.md) | JPA entity exposed through the API | Security, API |
| B4 | [store-checkout](1-beginner/B4-store-checkout.md) | State kept in a Spring singleton | Concurrency |
| B5 | [meeting-rooms](1-beginner/B5-meeting-rooms.md) | Errors returned as 200 | API contract |
| B6 | [newsletter](1-beginner/B6-newsletter.md) | Secrets stored in the code | Security |
| B7 | [product-search](1-beginner/B7-product-search.md) | SQL injection through concatenation | Security |
| B8 | [courier-quotes](1-beginner/B8-courier-quotes.md) | Catch-all `Utils` class and magic values | Readability |
| B9 | [warehouse](1-beginner/B9-warehouse.md) | Inner class used everywhere else | Design |
| B10 | [customer-onboarding](1-beginner/B10-customer-onboarding.md) | `Map<String, Map<...>>` as the request body | API contract |
| B11 | [support-tickets](1-beginner/B11-support-tickets.md) | Entity as the request body, internal fields in Swagger | API contract |
| B12 | [budget-shares](1-beginner/B12-budget-shares.md) | Division by a total that can be zero | Edge cases |
| **Intermediate** | | | |
| I1 | [blog](2-intermediate/I1-blog.md) | N+1 queries, in-memory filtering, no pagination | Performance |
| I2 | [batch-transfers](2-intermediate/I2-batch-transfers.md) | `@Transactional` that has no effect | Transactions |
| I3 | [payment-reminders](2-intermediate/I3-payment-reminders.md) | Tests that mock the logic they should check | Testing |
| I4 | [billing](2-intermediate/I4-billing.md) | Circular dependencies | Architecture |
| I5 | [subscriptions](2-intermediate/I5-subscriptions.md) | Per-type rules scattered around | Extensibility |
| I6 | [catalog](2-intermediate/I6-catalog.md) | Incomplete cache key, no eviction | Caching |
| I7 | [shipments](2-intermediate/I7-shipments.md) | HTTP call without timeout inside a transaction | Resilience |
| I8 | [direct-debits](2-intermediate/I8-direct-debits.md) | Scheduled job that is neither unique nor restartable | Planning |
| I9 | [leave-balance](2-intermediate/I9-leave-balance.md) | Over-engineering | Planning |
| I10 | [registrations](2-intermediate/I10-registrations.md) | Fragile tests, uncontrolled clock | Testing |
| I11 | [invoice-portal](2-intermediate/I11-invoice-portal.md) | Missing check on who owns the data | Security |
| I12 | [store-locator](2-intermediate/I12-store-locator.md) | Breaking API change without a new version | API contract, planning |
| I13 | [medical-appointments](2-intermediate/I13-medical-appointments.md) | Personal data in the logs | Security, GDPR |
| I14 | [sales-reports](2-intermediate/I14-sales-reports.md) | Business values hard-coded in SQL | Extensibility |
| I15 | [parts-catalog](2-intermediate/I15-parts-catalog.md) | Dead legacy code that slows the application down | Maintenance |
| **Expert** | | | |
| E1 | [ticketing](3-expert/E1-ticketing.md) | Lock released before the commit | Concurrency |
| E2 | [order-events](3-expert/E2-order-events.md) | Dual write to database and broker | Distributed systems |
| E3 | [payments](3-expert/E3-payments.md) | Retry without idempotency | Distributed systems |
| E4 | [multi-tenant-documents](3-expert/E4-multi-tenant-documents.md) | Tenant context leaking between threads | Security, concurrency |
| E5 | [customer-records](3-expert/E5-customer-records.md) | Migration incompatible with a rolling deployment | Planning |
| E6 | [cart-platform](3-expert/E6-cart-platform.md) | Microservices split too early | Architecture, planning |
| E7 | [trip-booking](3-expert/E7-trip-booking.md) | No compensation after a partial failure | Distributed systems |
| E8 | [project-board](3-expert/E8-project-board.md) | Oversized JPA aggregate | Design, concurrency |

## Checks performed

With Java 17, Maven 3.9.11 and Spring Boot 3.5.16:

- All 35 cases compile (37 applications, since E6 contains three). Out of 67 tests, 66 pass and 1 is deliberately disabled (I7).
- The main flaws of 33 cases were reproduced with temporary tests, not included here.
- B2: its own tests show the flaw. I9: this is a design judgment, there is nothing to reproduce.
- The 14 fixes that come with Java code were compiled inside a copy of their case, and a test confirmed that the flaw is gone. They sometimes rely on small classes that are not shown, such as exceptions. For example, E1 now sells exactly 200 tickets for 200 seats.
- I15: the unused code was removed in a copy, and the remaining tests still pass.
- The other 20 fixes are described in words only: they have not been implemented.
- Not reproduced, established by reading the code: the secondary flaws, the behavior across several servers (I8, E1, E5) and, for I10, the failures that depend on order, date or load. Only its fourth test was checked: a registration that throws no exception does not make it fail.
- E6: the number of calls and the failure when a neighbor is down were checked service by service, not with the three applications running together.

## Choosing cases

- **I5** may be closer to beginner level.
- **B7** may feel like an intermediate case to someone who has never heard of SQL injection.
- **Close pairs**: B3 and B11 (exposed entity), I8 and E3 (idempotency), E2 and E7 (partial failure). Use a pair as a progression, or pick just one.
- **Testing** is the main topic of B2, I3 and I10.
