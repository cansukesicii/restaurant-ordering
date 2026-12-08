package com.restaurant.order;

import com.restaurant.exception.OrderStateException;
import com.restaurant.model.MenuItem;
import com.restaurant.payment.Payment;
import com.restaurant.payment.PaymentMethod;

import java.time.LocalDate;

/** A cancelled order is final: nothing can be changed. */
class CancelledState implements OrderState {

    @Override
    public void addItem(Order order, MenuItem item, int quantity) {
        throw new OrderStateException("Cannot add items to cancelled order " + order.getId());
    }

    @Override
    public void removeItem(Order order, String itemId) {
        throw new OrderStateException("Cannot remove items from cancelled order " + order.getId());
    }

    @Override
    public Payment pay(Order order, PaymentMethod method, LocalDate date) {
        throw new OrderStateException("Cannot pay cancelled order " + order.getId());
    }

    @Override
    public void cancel(Order order) {
        throw new OrderStateException("Order " + order.getId() + " is already cancelled");
    }

    @Override
    public OrderStatus getStatus() {
        return OrderStatus.CANCELLED;
    }
}
