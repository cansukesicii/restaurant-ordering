package com.restaurant.exception;

/** Thrown when trying to remove an item that is not part of the order. */
public class ItemNotInOrderException extends NotFoundException {

    public ItemNotInOrderException(String orderId, String itemId) {
        super("Item " + itemId + " is not in order " + orderId);
    }
}
