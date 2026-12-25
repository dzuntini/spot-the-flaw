# E3 - payments

**Flaw**: a timeout means "I don't know", not "it failed". `PaymentService` retries as if nothing had happened.

**Consequence**: the bank charged the card, the response was lost, and the second attempt charges it again. After three timeouts, we say "declined" to a customer who may have been charged three times. A double click also causes two charges.

**Why the tests are green**: `retriesWhenTheGatewayDoesNotRespond` approves the flaw (`times(2)`). It is the expert version of case B2.

**Fix**
- A stable idempotency key per payment intent, saved before the call and reused on every attempt; the gateway must support it.
- An `UNKNOWN` status, resolved by querying the gateway or by reconciliation.
- A unique constraint per order, for the double click.
- Spaced-out retries, only on errors where retrying is safe.

**Trap**: generating the key inside the loop, which makes it useless.
