package com.restaurant.model;

import java.math.BigDecimal;

/** A main dish or starter. Tax rate: 10%. */
public class Food extends MenuItem {

    private static final BigDecimal TAX_RATE = new BigDecimal("0.10");

    public Food(String id, String name, BigDecimal price) {
        super(id, name, price);
    }

    @Override
    public MenuCategory getCategory() {
        return MenuCategory.FOOD;
    }

    @Override
    public BigDecimal getTaxRate() {
        return TAX_RATE;
    }
}
