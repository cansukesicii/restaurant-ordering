package com.restaurant.exception;

/** Thrown when an item is added to an order with a quantity of zero or less. */
public class InvalidQuantityException extends ValidationException {

    public InvalidQuantityException(int quantity) {
        super("Quantity must be greater than zero, but was " + quantity);
    }
}
