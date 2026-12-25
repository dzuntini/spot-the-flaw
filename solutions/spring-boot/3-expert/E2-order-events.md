# E2 - order-events

**Flaw**: `place()` writes to the database and to the broker, which do not share a transaction. The broker is not to blame.

**Consequence**: if stock is short, the order is rolled back but the message has already gone: that is the ghost order.

**Why the tests are green**: `rollsBackTheOrderWhenStockIsShort` checks the database, not the broker.

**Tempting but wrong**: publishing after the commit (`@TransactionalEventListener(AFTER_COMMIT)`). Ghost orders disappear, but a crash between the commit and the send loses the message: that is the "other way round" mentioned in the README.

**Fix**: the *outbox* pattern. The message is inserted into an `outbox` table in the same transaction, then a separate process publishes it and marks it as sent. Delivery is "at least once", so the consumer must ignore duplicates using a message identifier.

**To discuss**: home-made outbox, Debezium or Spring Modulith; message ordering; cleaning up the table.
