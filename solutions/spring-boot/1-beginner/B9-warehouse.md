# B9 - warehouse

**Flaw**: `Movement` is an inner class of `StockService`, but it is used by four other classes. It is a concept of its own, locked inside a service.

**Consequence**
- `ReceivingService` must write `stockService.new Movement(...)`: you need a service instance to describe a piece of data.
- Each `Movement` keeps a hidden reference to `StockService`.
- Jackson cannot build one from JSON, hence the request parameters in the controller.
- Any change to `StockService` affects everyone who only wants a `Movement`.

**Why the tests are green**: they work around the problem by creating a `StockService` each time, even to test the report.

**Fix**: a separate file and an immutable type.

```java
public record Movement(String sku, int quantity, String reason) {
    public boolean isIncoming() {
        return quantity > 0;
    }
}
```

**Trap**: adding `static` fixes the hidden reference and JSON, but the type still belongs to the wrong class.

**To discuss**: when is a nested class a good choice? When only the enclosing class uses it, such as a builder or a private key type.

**Secondary flaws**: public mutable fields, stock that can go negative.
