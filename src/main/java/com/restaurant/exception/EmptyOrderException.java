package com.restaurant.exception;

/** Thrown when trying to pay an order that has no items. */
public class EmptyOrderException extends OrderStateException {

    public EmptyOrderException(String orderId) {
        super("Order " + orderId + " has no items and cannot be paid");
    }
}
