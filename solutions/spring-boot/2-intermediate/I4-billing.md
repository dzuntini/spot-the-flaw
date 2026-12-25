# I4 - billing

**Flaw**: `OrderService`, `InvoiceService` and `CustomerService` depend on one another, and `allow-circular-references=true` hides the problem.

**Consequence**: without that property, the application does not start. No service can be tested or changed on its own. The "preferred customer" rule also depends on call order: the current order is already included in the total.

**Fix**: a `ConfirmOrder` use case orchestrates the three services, which no longer know each other. It reads the total and the unpaid count, then passes them as parameters. Next, remove the property and switch to constructor injection, which stops the cycle from coming back.

**Trap**: `@Lazy` hides the cycle, it does not remove it.
