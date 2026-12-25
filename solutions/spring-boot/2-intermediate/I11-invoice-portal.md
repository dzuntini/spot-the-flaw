# I11 - invoice-portal

**Flaw**: `find()` and `dispute()` receive the user but only use it for the log. They never check that the invoice belongs to them.

**Consequence**: by changing the number, any customer can read another's invoice, and even dispute it. This is the most common API flaw in the OWASP ranking (*Broken Object Level Authorization*).

**Why the tests are green**: they check that a customer sees their own invoices, and that login is required. Nobody tests Bob asking for Alice's invoice.

**Fix**: include the owner in the query, so that the check cannot be forgotten.

```java
Optional<Invoice> findByIdAndOwner(Long id, String owner);
```

Return 404 rather than 403, so as not to reveal that the invoice exists. Add a "someone else's data" test for each endpoint that takes an identifier.

**Trap**: replacing the numbers with UUIDs. They are harder to guess, but a shared link is enough to get in.
