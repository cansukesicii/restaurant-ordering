package com.restaurant.exception;

/**
 * Base exception of the restaurant domain.
 * Every exception thrown by this system extends this class,
 * so a caller can catch all domain errors with one catch block.
 * It is unchecked (RuntimeException) because these are rule violations
 * the caller cannot recover from in a generic way.
 */
public abstract class RestaurantException extends RuntimeException {

    protected RestaurantException(String message) {
        super(message);
    }
}
