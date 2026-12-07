package com.restaurant.model;

import java.math.BigDecimal;

/** A beverage. Tax rate: 20%. */
public class Drink extends MenuItem {

    private static final BigDecimal TAX_RATE = new BigDecimal("0.20");

    public Drink(String id, String name, BigDecimal price) {
        super(id, name, price);
    }

    @Override
    public MenuCategory getCategory() {
        return MenuCategory.DRINK;
    }

    @Override
    public BigDecimal getTaxRate() {
        return TAX_RATE;
    }
}
