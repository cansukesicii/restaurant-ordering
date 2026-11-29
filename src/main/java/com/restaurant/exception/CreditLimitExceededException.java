package com.restaurant.exception;

import java.math.BigDecimal;

/** Thrown when a credit card payment is larger than the card's available limit. */
public class CreditLimitExceededException extends PaymentException {

    public CreditLimitExceededException(BigDecimal amount, BigDecimal availableLimit) {
        super("Amount " + amount + " exceeds available credit limit " + availableLimit);
    }
}
