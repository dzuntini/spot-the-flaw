package com.example.promo;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class DiscountService {

    private static final Logger log = LoggerFactory.getLogger(DiscountService.class);

    private static final Map<String, Integer> CODES = Map.of(
            "WELCOME", 10,
            "SALE", 30);

    public BigDecimal apply(BigDecimal price, String code) {
        try {
            if (price.signum() < 0) {
                throw new IllegalArgumentException("Negative price");
            }
            int percentage = CODES.get(code);
            BigDecimal discount = price.multiply(BigDecimal.valueOf(percentage))
                    .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
            return price.subtract(discount);
        } catch (Exception e) {
            log.warn("Error while computing the discount");
            return BigDecimal.ZERO;
        }
    }

    public BigDecimal installment(BigDecimal total, int months) {
        try {
            return total.divide(BigDecimal.valueOf(months), 2, RoundingMode.HALF_UP);
        } catch (Exception e) {
            return BigDecimal.valueOf(-1);
        }
    }
}
