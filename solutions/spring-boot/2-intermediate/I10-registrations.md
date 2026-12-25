# I10 - registrations

**Flaw**: the service reads the system clock and starts an uncontrolled background task; the tests work around it as best they can.

| Test | Problem |
|---|---|
| `registrationWithReducedPrice` | Hard-coded date: will fail from mid-May 2030 |
| `aliceIsRegistered` | Depends on the previous test through a `static` field; fails when run alone |
| `confirmationSent` | `Thread.sleep(200)`: random on a busy machine, and depends on the first test |
| `registrationClosesTwentyFourHoursBefore` | Does nothing on Sundays, and stays green if no exception is thrown |

**Fix**: inject a `Clock` (fixed in tests) and an `Executor` (synchronous in tests), create a new service for each test, and use `assertThatThrownBy`. Test the exact 24-hour and 30-day limits.

**Secondary flaw**: the price comes from the HTTP client, which can therefore choose what it pays.
