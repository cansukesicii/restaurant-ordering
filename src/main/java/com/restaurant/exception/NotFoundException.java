package com.restaurant.exception;

/** Base class for "the thing you asked for does not exist" errors. */
public abstract class NotFoundException extends RestaurantException {

    protected NotFoundException(String message) {
        super(message);
    }
}
