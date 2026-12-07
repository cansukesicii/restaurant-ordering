package com.restaurant.model;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Small helper for money values. All amounts are kept with 2 decimals.
 * BigDecimal is used instead of double because double cannot store 0.1 exactly.
 */
public final class Money {

    private Money() {
        // utility class, no instances
    }

    public static BigDecimal of(String amount) {
        return round(new BigDecimal(amount));
    }

    public static BigDecimal round(BigDecimal amount) {
        return amount.setScale(2, RoundingMode.HALF_UP);
    }
}
