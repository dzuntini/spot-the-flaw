# I2 - batch-transfers

**Flaw**: two independent causes.
1. `processBatch()` calls `transfer()` on `this`. The call bypasses the Spring proxy, so there is no transaction around it.
2. `TransferException` is a checked exception. By default, Spring only rolls back on `RuntimeException` and `Error`.

**Consequence**: if the destination account is unknown, the debit remains. Fixing only one of the two causes is not enough.

**Why the tests are green**: `countsBatchFailures` checks the report, never the balances.

**Fix**: move `transfer()` to another bean, and make the exception unchecked or add `rollbackFor = TransferException.class`. Check the balances after a failure.

**Trap**: putting `@Transactional` on `processBatch()` runs the whole batch in one transaction, and the caught exception still does not undo the debit.

**Secondary flaws**: no check on the balance or on the sign of the amount, no protection against concurrent updates.
