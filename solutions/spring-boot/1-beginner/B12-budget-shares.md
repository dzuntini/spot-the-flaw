# B12 - budget-shares

**Flaw**: `percentage()` divides by the total without ever asking whether that total can be zero.

**Consequence**: a new balance sheet has its categories, but every amount is 0. The calculation becomes 0 / 0, `BigDecimal` throws an `ArithmeticException` ("/ by zero") and the user gets a 500 error, for a perfectly normal situation.

The total can also be zero **with** expenses: +10 and a refund of -10. An "is the balance sheet empty?" check would miss that case.

**Why the tests are green**: `acceptsABalanceSheetWithoutLines` looks like it covers the empty case. But without any line, the division never runs. The real case is lines that exist and are all at zero.

**Fix**: test the total itself, and return a value that means "not applicable".

```java
private BigDecimal percentage(BigDecimal amount, BigDecimal total) {
    if (total.signum() == 0) {
        return null;   // no meaningful share: displayed as "n/a"
    }
    return amount.multiply(BigDecimal.valueOf(100)).divide(total, 2, RoundingMode.HALF_UP);
}
```

Document this `null` in the API, and add two tests: every line at zero, and lines that cancel out.

**The business must decide**: "n/a", 0%, or a message such as "No expenses yet". 0% is easy to display but debatable: the shares no longer add up to 100%, and in the +10 / -10 case it is simply wrong.

**Traps**
- Switching to `double`: 0.0 / 0.0 throws nothing and gives `NaN`, which spreads silently. `Math.round(NaN)` even returns 0.
- Catching `ArithmeticException` and returning 0: this is the flaw of B2.
- Replacing a zero total with 1 "to avoid the error": in the +10 / -10 case, it shows 1000%.

**Secondary flaws**: rounded shares may not add up to exactly 100% (three equal categories give 99.99%); negative amounts give negative shares, or shares above 100%; an unknown year returns an empty list instead of a 404.

**Takeaway**: for every division, ask "when is the divisor zero?" It is often on the first day of a year, a project or a customer.
