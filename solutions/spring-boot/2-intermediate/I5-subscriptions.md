# I5 - subscriptions

**Flaw**: the rules for one subscription type are spread over three classes, with silent default values.

**Consequence**: `STUDENT` fell into every `default`: free, zero downloads, labelled "Unknown".

**Why the tests are green**: they list the old types by hand.

**Fix**: gather the data in the enum, so that adding a type forces you to fill in everything.

```java
public enum SubscriptionType {
    FREE("Discovery", "0", 0, false),
    STANDARD("Standard", "9.99", 10, false),
    PREMIUM("Premium", "19.99", 100, true);

    private final String label;
    private final BigDecimal monthlyPrice;
    private final int downloadsPerMonth;
    private final boolean offlineAccess;

    SubscriptionType(String label, String monthlyPrice, int downloadsPerMonth, boolean offlineAccess) {
        this.label = label;
        this.monthlyPrice = new BigDecimal(monthlyPrice);
        this.downloadsPerMonth = downloadsPerMonth;
        this.offlineAccess = offlineAccess;
    }

    public String label() { return label; }
    public BigDecimal monthlyPrice() { return monthlyPrice; }
    public int downloadsPerMonth() { return downloadsPerMonth; }
    public boolean offlineAccess() { return offlineAccess; }
}
```

`STUDENT` is left out on purpose: the business must first decide on its price and entitlements.

If prices change often, put them in the database or in configuration. Another option: a `switch` expression without `default`, which the compiler checks.

**To discuss**: three strategy hierarchies would be excessive here (see case I9).
