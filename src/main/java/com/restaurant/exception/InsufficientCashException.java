package com.restaurant.exception;

import java.math.BigDecimal;

/** Thrown when the cash given by the customer is less than the amount to pay. */
public class InsufficientCashException extends PaymentException {

    public InsufficientCashException(BigDecimal given, BigDecimal required) {
        super("Cash given (" + given + ") is less than the amount due (" + required + ")");
    }
}
