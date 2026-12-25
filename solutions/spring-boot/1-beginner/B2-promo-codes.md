# B2 - promo-codes

**Flaw**: `DiscountService` catches every exception and returns `0` or `-1`. The tests `unknownCode_returnsZero`, `negativePrice_returnsZero`, `nullPrice_doesNotCrash` and `zeroMonths_returnsMinusOne` lock this behavior in.

**Consequence**: a typo in the promo code makes the order free. Worse, fixing the bug breaks the tests, so people hesitate to fix it.

**Fix**: first rewrite the tests from the business rule, then the service.

```java
@Test
void unknownCode_isRejected() {
    assertThatThrownBy(() -> service.apply(new BigDecimal("100"), "DOESNOTEXIST"))
            .isInstanceOf(UnknownPromoCodeException.class);
}
```

**Takeaway**: coverage measures which code runs, not whether the assertions are right.

**Secondary flaws**: the log loses the cause of the error; rounding installments loses cents (€100 over 3 months gives €99.99).
