# B8 - courier-quotes

**Flaw**: `Utils` mixes pricing, labels, validation, dates and text. The rules are hidden behind numbers and one-letter names: `t`, `b`, `31.5`, `0.85`, `2.35`, `1.2`.

**Consequence**: in `calc`, type 3 has the highest rate; in `label`, type 2 is international and type 3 is express. Nothing says which one is right. An unknown type, such as 99, is labelled "Express" and charged at the standard rate.

**Why the tests are green**: they repeat the same numbers without giving them a meaning.

**Fix**: a `DeliveryType` enum with label and multiplier, a `QuoteCalculator` with named constants (`MAX_WEIGHT_KG`, `VAT_RATE`), and exceptions instead of `-1`. Before that, ask the business what type 3 is.

**Secondary flaws**: `SimpleDateFormat` shared between threads (wrong dates under load), `lastError` static and shared by all requests, `double` for money, a boolean parameter that is unreadable at the call site.

**To discuss**: a utility class is not bad in itself; `round` could live in one. The problem is putting business rules there.
