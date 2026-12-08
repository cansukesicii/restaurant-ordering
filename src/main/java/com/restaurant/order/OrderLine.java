package com.restaurant.order;

import com.restaurant.exception.InvalidQuantityException;
import com.restaurant.model.MenuItem;
import com.restaurant.model.Money;

import java.math.BigDecimal;

/** One line of an order: a menu item and how many of it. */
public class OrderLine {

    private final MenuItem item;
    private final int quantity;

    public OrderLine(MenuItem item, int quantity) {
        if (quantity <= 0) {
            throw new InvalidQuantityException(quantity);
        }
        this.item = item;
        this.quantity = quantity;
    }

    /** Returns a new line with the extra quantity added (lines are immutable). */
    public OrderLine withAddedQuantity(int extra) {
        return new OrderLine(item, quantity + extra);
    }

    /** Price without tax: unit price x quantity. */
    public BigDecimal getSubtotal() {
        return Money.round(item.getPrice().multiply(BigDecimal.valueOf(quantity)));
    }

    /** Tax of this line: subtotal x tax rate of the item. */
    public BigDecimal getTax() {
        return Money.round(getSubtotal().multiply(item.getTaxRate()));
    }

    public MenuItem getItem() {
        return item;
    }

    public int getQuantity() {
        return quantity;
    }
}
