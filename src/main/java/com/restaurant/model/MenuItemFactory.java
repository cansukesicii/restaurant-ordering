package com.restaurant.model;

import com.restaurant.exception.ValidationException;

import java.math.BigDecimal;

/**
 * Factory pattern: creates the correct MenuItem subclass from a category.
 * Callers do not need to know the concrete classes (Food, Drink, Dessert).
 */
public final class MenuItemFactory {

    private MenuItemFactory() {
        // static factory, no instances
    }

    public static MenuItem create(MenuCategory category, String id, String name, BigDecimal price) {
        if (category == null) {
            throw new ValidationException("Menu category must not be null");
        }
        switch (category) {
            case FOOD:
                return new Food(id, name, price);
            case DRINK:
                return new Drink(id, name, price);
            case DESSERT:
                return new Dessert(id, name, price);
            default:
                throw new ValidationException("Unknown menu category: " + category);
        }
    }
}
