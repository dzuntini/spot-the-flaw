package com.example.promo;

import java.math.BigDecimal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/price")
public class DiscountController {

    private final DiscountService discountService;

    public DiscountController(DiscountService discountService) {
        this.discountService = discountService;
    }

    @GetMapping("/discount")
    public BigDecimal discount(@RequestParam BigDecimal price, @RequestParam String code) {
        return discountService.apply(price, code);
    }

    @GetMapping("/installment")
    public BigDecimal installment(@RequestParam BigDecimal total, @RequestParam int months) {
        return discountService.installment(total, months);
    }
}
