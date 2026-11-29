package com.restaurant.exception;

/** Thrown when an operation is not allowed in the current state of an order (e.g. adding to a paid order). */
public class OrderStateException extends RestaurantException {

    public OrderStateException(String message) {
        super(message);
    }
}
