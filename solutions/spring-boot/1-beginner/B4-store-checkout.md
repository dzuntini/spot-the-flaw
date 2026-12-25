# B4 - store-checkout

**Flaw**: `CheckoutService` keeps `checkoutNumber` and `items` in its fields, but Spring creates a single instance for all requests.

**Consequence**: checkout 2 shows the items scanned at checkout 1.

**Why the tests are green**: `new CheckoutService()` for each test, and only one checkout at a time.

**Fix**: a stateless service, with receipts stored by checkout number in a dedicated store (a database, or at the very least a concurrent map).

**Secondary flaws**: field injection; the `number` parameter ignored in `scan()` and `receipt()` was a clue.
