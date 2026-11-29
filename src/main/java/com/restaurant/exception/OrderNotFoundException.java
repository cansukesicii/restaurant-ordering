package com.restaurant.exception;

/** Thrown when an order id does not exist in the repository. */
public class OrderNotFoundException extends NotFoundException {

    public OrderNotFoundException(String orderId) {
        super("Order not found: " + orderId);
    }
}
