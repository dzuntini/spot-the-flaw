package com.example.parts;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * @deprecated since 2019, prices now come from the catalog
 */
@Deprecated
public class LegacyPriceCalculator {

    public BigDecimal withMargin(BigDecimal purchasePrice) {
        return purchasePrice.multiply(new BigDecimal("1.35")).setScale(2, RoundingMode.HALF_UP);
    }
}
