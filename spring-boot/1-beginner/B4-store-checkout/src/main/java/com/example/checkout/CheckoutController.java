package com.example.checkout;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/checkouts/{number}")
public class CheckoutController {

    @Autowired
    private CheckoutService checkoutService;

    @PostMapping("/opening")
    public void open(@PathVariable int number) {
        checkoutService.open(number);
    }

    @PostMapping("/items")
    public void scan(@PathVariable int number, @RequestBody Item item) {
        checkoutService.scan(item);
    }

    @GetMapping("/receipt")
    public String receipt(@PathVariable int number) {
        return checkoutService.receipt();
    }
}
