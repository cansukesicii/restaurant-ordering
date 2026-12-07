package com.restaurant.model;

import com.restaurant.exception.ValidationException;

import java.math.BigDecimal;
import java.util.Objects;

/**
 * Abstract base class for everything that can be ordered.
 * Subclasses decide their category and their tax rate (polymorphism).
 * Instances are immutable.
 */
public abstract class MenuItem {

    private final String id;
    private final String name;
    private final BigDecimal price;

    protected MenuItem(String id, String name, BigDecimal price) {
        if (id == null || id.isBlank()) {
            throw new ValidationException("Menu item id must not be blank");
        }
        if (name == null || name.isBlank()) {
            throw new ValidationException("Menu item name must not be blank");
        }
        if (price == null || price.signum() <= 0) {
            throw new ValidationException("Menu item price must be greater than zero");
        }
        this.id = id;
        this.name = name;
        this.price = Money.round(price);
    }

    public abstract MenuCategory getCategory();

    /** Tax rate as a fraction, e.g. 0.10 for 10%. */
    public abstract BigDecimal getTaxRate();

    /** Price of one unit including tax. */
    public BigDecimal getPriceWithTax() {
        return Money.round(price.add(price.multiply(getTaxRate())));
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public BigDecimal getPrice() {
        return price;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof MenuItem)) {
            return false;
        }
        return id.equals(((MenuItem) o).id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
