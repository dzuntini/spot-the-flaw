# E7 - trip-booking

**Flaw**: `book()` relies on `@Transactional` to cancel everything, but the transaction only covers our database. The airline and the hotel are not part of it.

**Consequence**: if the payment is declined, our trip disappears but both bookings remain. We no longer even have their references to cancel them.

**Why the tests are green**: `cancelsEverythingWhenThePaymentIsDeclined` checks only our database, despite its name.

**Fix**: a *saga*, meaning a series of steps saved one by one, each with its compensation.
- Save the trip as `PENDING` and **commit** before the first call.
- Save each reference as soon as it is received.
- On failure, cancel in reverse order, then set the trip to `CANCELLED`.
- A background task resumes trips that are stuck; every call must therefore be idempotent (see E3).

Also review the order of the steps: authorize the payment first, book, then capture the payment. A payment authorization is easy to release.

**Trap**: a simple `try/catch` that calls `cancel()`. It handles the declined payment, but not a crash of our application, nor a cancellation that fails.

**To discuss**: orchestration or events; what to do when a partner does not allow cancellation; when to alert a human.

**Difference from E2**: E2 is about losing a message; here, several external systems must be undone.
