# I14 - sales-reports

**Flaw**: business rules are hard-coded in the SQL of `SalesReportRepository`, and copied three times with differences.

| Value | Meaning | Who changes it |
|---|---|---|
| `'FR'` | Country | Management, when a new country opens |
| `status = 3` | Probably "paid", documented nowhere | Development |
| `agency_id IN (...)` | Open agencies | The network, at each opening |
| `1.20` | French VAT | The law, and it varies by product |
| `2026-01-01` | Current year | The calendar |

**Consequence**
- Agency 6, Belgium and every sale from 2027 are missing, without any error.
- The queries do not agree: the count includes status 4, the revenue does not, and agency 4 can never be the best.

**Why the tests are green**: the test data contains exactly the expected values.

**Fix**: pass the year and the country as parameters, replace the agency list with a join on an `agency` table, name the status in an enum, store the VAT rate on each sale, and write the shared filter only once.

```java
private static final String PAID_SALES = """
         FROM sale s JOIN agency a ON a.id = s.agency_id
         WHERE a.active = TRUE AND s.country = ? AND s.status = ?
           AND s.sale_date >= ? AND s.sale_date < ?
        """;

public SalesReport report(int year, String country) {
    LocalDate from = LocalDate.of(year, 1, 1);
    Object[] filter = {country, SaleStatus.PAID.code(), from, from.plusYears(1)};

    Integer count = jdbc.queryForObject("SELECT COUNT(*)" + PAID_SALES, Integer.class, filter);
    BigDecimal revenue = jdbc.queryForObject(
            "SELECT CAST(COALESCE(SUM(s.total / (1 + s.vat_rate)), 0) AS DECIMAL(10, 2))" + PAID_SALES,
            BigDecimal.class, filter);
    List<Integer> ranking = jdbc.queryForList(
            "SELECT s.agency_id" + PAID_SALES + " GROUP BY s.agency_id ORDER BY SUM(s.total) DESC LIMIT 1",
            Integer.class, filter);
    return new SalesReport(count, revenue, ranking.isEmpty() ? null : ranking.get(0));
}
```

This assumes an `agency` table with an `active` column, a `vat_rate` column on `sale`, and a `SaleStatus` enum.

**Trap**: moving the same constants to a Java class. It is easier to read, but still needs a release for each new agency.

**To discuss**: not everything has to be configurable (see I9). The right question is "who decides on this value, and how often?"
