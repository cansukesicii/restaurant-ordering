package com.restaurant.exception;

import java.math.BigDecimal;

/** Thrown when a meal card does not have enough balance for the payment. */
public class InsufficientBalanceException extends PaymentException {

    public InsufficientBalanceException(BigDecimal amount, BigDecimal balance) {
        super("Meal card balance " + balance + " is not enough for " + amount);
    }
}
