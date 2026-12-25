package com.example.checkout;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class CheckoutService {

    private int checkoutNumber;
    private List<Item> items = new ArrayList<>();

    public void open(int checkoutNumber) {
        this.checkoutNumber = checkoutNumber;
        this.items = new ArrayList<>();
    }

    public void scan(Item item) {
        items.add(item);
    }

    public String receipt() {
        BigDecimal total = BigDecimal.ZERO;
        for (Item item : items) {
            total = total.add(item.price());
        }
        return "Checkout " + checkoutNumber + " - " + items.size() + " item(s) - " + total + " EUR";
    }
}
