package com.restaurant.payment;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Strategy pattern: every payment method has its own rules,
 * but the order only knows this interface.
 * The date is a parameter so the code never reads the system clock.
 */
public interface PaymentMethod {

    Payment pay(BigDecimal amount, LocalDate date);

    String getName();
}
