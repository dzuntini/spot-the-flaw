# I3 - payment-reminders

**Flaw**: `ReminderServiceTest` mocks `Invoice` and `PenaltyCalculator`, exactly the rules it should check. `PenaltyCalculatorTest` settles for `isNotNull()`.

**Consequence**: two bugs go unnoticed.
- `isOverdue` is inverted: `isAfter` instead of `isBefore`.
- The rate is 10 instead of 0.10: a €1,000 penalty on a €100 invoice.

**Fix**: use real `Invoice` objects and a real calculator, and mock only the boundary (`MailSender`). Test an overdue invoice, one not yet due and one due today.

**Takeaway**: mock what leaves the system, not the business objects.
