# I6 - catalog

**Flaw**
1. The key `#productId` ignores the currency.
2. `updatePrice()` does not evict the cache.

**Consequence**: the first currency requested is served to everyone, and the old price stays until a restart.

**Why the tests are green**: `@InjectMocks` creates the service without Spring, hence without a cache.

**Fix**: cache only the price in euros, convert afterwards, and evict the key when the price changes. Another option: a composite key with `allEntries = true` on eviction. Test with the Spring context.

**Secondary flaws**: in-memory cache with no limit or expiry, inconsistent as soon as there are several instances; unknown currency not handled; hard-coded exchange rates.
