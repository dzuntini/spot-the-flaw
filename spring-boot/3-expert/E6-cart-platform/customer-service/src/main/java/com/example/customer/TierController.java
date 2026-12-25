package com.example.customer;

import java.util.Set;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/customers")
public class TierController {

    private static final Set<String> GOLD = Set.of("alice");

    @GetMapping("/{customer}/tier")
    public String tier(@PathVariable String customer) {
        return GOLD.contains(customer) ? "GOLD" : "STANDARD";
    }
}
