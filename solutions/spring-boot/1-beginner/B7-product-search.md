# B7 - product-search

**Flaw**: `ProductSearchRepository.search()` builds the SQL by concatenating `text` and `sort`.

**Consequence**: O'Brien's apostrophe breaks the query, which proves that user input is executed as SQL. A `UNION` in the search box returns the passwords of the `account` table: this was reproduced.

**Why the tests are green**: they only search for harmless words.

**Fix**: a bound parameter for the text, and a list of allowed values for the sort order.

```java
private static final Map<String, String> SORTS = Map.of("name", "name", "price", "price DESC");

public List<Product> search(String text, String sort) {
    String orderBy = SORTS.get(sort);
    if (orderBy == null) {
        throw new IllegalArgumentException("Unknown sort: " + sort);   // to be translated into a 400
    }
    return jdbc.query("SELECT id, name, price FROM product WHERE visible = TRUE"
                    + " AND LOWER(name) LIKE ? ORDER BY " + orderBy,
            (rs, row) -> new Product(rs.getInt("id"), rs.getString("name"), rs.getBigDecimal("price")),
            "%" + text.toLowerCase() + "%");
}
```

**Traps**: removing apostrophes by hand (other attacks remain, and O'Brien still finds nothing); thinking that a `?` can replace a column name in `ORDER BY`.

**Secondary flaws**: `%` and `_` typed by the user act as wildcards, no pagination, a database account with too many rights.
