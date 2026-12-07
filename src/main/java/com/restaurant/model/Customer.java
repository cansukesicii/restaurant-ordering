package com.restaurant.model;

import com.restaurant.exception.ValidationException;

/** A customer of the restaurant. Immutable. */
public class Customer {

    private final String id;
    private final String name;

    public Customer(String id, String name) {
        if (id == null || id.isBlank()) {
            throw new ValidationException("Customer id must not be blank");
        }
        if (name == null || name.isBlank()) {
            throw new ValidationException("Customer name must not be blank");
        }
        this.id = id;
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}
