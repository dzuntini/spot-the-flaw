# E1 - ticketing

**Flaw**: `synchronized` and `@Transactional` are on the same method. The proxy opens the transaction before entering the method and commits after leaving it. The lock is therefore released **before** the commit.

**Consequence**: another thread enters, reads the old number of seats and sells the same one. Measured with 10 threads and 600 requests: 323 tickets sold for 200 seats. With several servers, `synchronized` would protect nothing anyway.

**Why the tests are green**: purchases are made one after the other.

**Fix**: let the database decide, for example with a conditional update.

```java
@Modifying
@Query("update Show s set s.remainingSeats = s.remainingSeats - 1 "
     + "where s.id = :id and s.remainingSeats > 0")
int takeSeat(Long id);   // 0 rows updated = sold out
```

**Alternatives to compare**: `@Version` with retries (good when conflicts are rare), `PESSIMISTIC_WRITE` (simple, but queues the buyers). Add a `CHECK (remaining_seats >= 0)` constraint and a concurrent test.

**Trap**: the `CHECK` constraint alone is not enough, because two threads can write the same positive value.
