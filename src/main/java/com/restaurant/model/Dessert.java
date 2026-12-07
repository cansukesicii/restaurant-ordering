package com.restaurant.model;

import java.math.BigDecimal;

/** A dessert. Tax rate: 10%. */
public class Dessert extends MenuItem {

    private static final BigDecimal TAX_RATE = new BigDecimal("0.10");

    public Dessert(String id, String name, BigDecimal price) {
        super(id, name, price);
    }

    @Override
    public MenuCategory getCategory() {
        return MenuCategory.DESSERT;
    }

    @Override
    public BigDecimal getTaxRate() {
        return TAX_RATE;
    }
}
