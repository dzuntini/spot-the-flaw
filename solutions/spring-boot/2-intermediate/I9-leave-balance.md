# I9 - leave-balance

**Flaw**: ten classes and interfaces, not counting the controller, to compute `25 - daysTaken`. Strategy, factory, template method, builder and single-implementation interfaces answer a need that never came.

**Consequence**: understanding and changing the code is expensive, and the untyped parameter map moves errors from compile time to run time.

**Fix**

```java
@Service
public class LeaveBalanceService {
    private static final int ANNUAL_ENTITLEMENT = 25;

    public int balance(int daysTaken) {
        return ANNUAL_ENTITLEMENT - daysTaken;
    }
}
```

**To discuss**: at which second real case does an abstraction start to pay off? This is the counterpoint to case I5.
