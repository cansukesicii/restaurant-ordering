package com.restaurant.exception;

/** Thrown when an object is created or called with invalid data (blank name, negative price...). */
public class ValidationException extends RestaurantException {

    public ValidationException(String message) {
        super(message);
    }
}
