# I7 - shipments

**Flaw**: `ship()` calls the carrier in the middle of a transaction, with no timeout, using a `RestTemplate` created on the spot and a hard-coded URL.

**Consequence**: each slow call holds a database connection. With a pool of 5, five slow calls are enough for `list()`, which is unrelated, to fail for lack of a connection. If the transaction fails after the call, the carrier has a label but we have no parcel.

**Why the tests are green**: the only useful test is `@Disabled`.

**Fix**
1. Save the parcel as `PENDING` in a short transaction.
2. Call the carrier outside any transaction, with connect and read timeouts.
3. Save the number in a second transaction, and plan a retry for parcels left pending.

Put the call behind a `Carrier` interface, with the URL in configuration, and test it against a fake HTTP server.

**Trap**: a larger pool only delays the outage.
