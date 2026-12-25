# B1 - online-shop

**Flaw**: `OrderController` computes discount, VAT and shipping, manages stock and talks directly to the repositories. The calculation is copied in `quote()` and `placeOrder()`.

**Consequence**: the copies have drifted apart (`>= 100` versus `> 100`). For €100 before tax, the quote says €108 and the order charges €120. The CSV import would need a third copy.

**Why the tests are green**: they test neither the quote nor the €100 threshold.

**Fix**: a `PriceCalculator` with no web dependency, used by a transactional `OrderService`. The controller only translates HTTP. Also ask the business which threshold is the right one.

**Secondary flaws**: `double` used for money, no transaction around stock and order, quantity not validated in the quote, entity returned by the API.
