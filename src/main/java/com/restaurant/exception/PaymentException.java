package com.restaurant.exception;

/** Base class for all payment failures. */
public abstract class PaymentException extends RestaurantException {

    protected PaymentException(String message) {
        super(message);
    }
}
