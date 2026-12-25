# I13 - medical-appointments

**Flaw**: personal data ends up in the logs through three paths.
1. `RequestLoggingFilter` writes every header, including `Authorization`.
2. `log.info("Booking {}", request)` uses the record's `toString()`, which prints every field.
3. The "slot already taken" message contains the previous patient's file.

**Consequence**: social security numbers, reasons for visits and access tokens can be read by 60 people for five years. Erasing a patient's data becomes almost impossible. The API also tells one patient the name of another.

**Why the tests are green**: none of them reads the logs or tests a slot that is already taken.

**Fix**: log technical identifiers only (`appointmentId`, a correlation identifier), list the headers that may be logged, return a neutral message for a conflict, and redefine `toString()` on sensitive types. Add a test with `OutputCaptureExtension` that checks these values are absent.

**In production**: purge the existing logs, revoke the exposed tokens, shorten retention, and inform the person in charge of data protection.

**Trap**: relying only on a masking regular expression. It always misses a format.
