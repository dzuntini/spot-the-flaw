package com.example.courier;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/quotes")
public class QuoteController {

    @GetMapping
    public ResponseEntity<Quote> quote(@RequestParam double weight, @RequestParam int type,
                                       @RequestParam String zipCode) {
        if (!Utils.isValid(zipCode)) {
            return ResponseEntity.badRequest().build();
        }
        double price = Utils.calc(weight, type, true);
        if (price == -1) {
            return ResponseEntity.unprocessableEntity().build();
        }
        return ResponseEntity.ok(new Quote(Utils.label(type), price, Utils.today()));
    }
}
