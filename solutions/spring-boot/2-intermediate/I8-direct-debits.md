# I8 - direct-debits

**Flaw**: `MonthlyDirectDebitJob` assumes one instance, one run and no errors.

**Consequence**
- Three servers produce three debits.
- A single invalid IBAN stops everything.
- The rollback then erases the record of debits already sent to the bank; a rerun sends them again.
- If the application is down at 2 a.m., the month is skipped without any alert.

**Why the tests are green**: a single run, with valid data.

**Fix**
- A unique constraint on `(subscriber_id, month)` and a status per debit, so that reruns are safe.
- One short transaction per subscriber, with errors isolated and reported.
- A shared lock (ShedLock or clustered Quartz) to avoid parallel runs.
- A unique reference sent to the bank.

**Trap**: the lock alone does not protect against a manual rerun; the unique constraint does.

**Secondary flaws**: all subscribers loaded in memory, implicit time zone.
