package com.restaurant.order;

import com.restaurant.exception.OrderStateException;
import com.restaurant.model.MenuItem;
import com.restaurant.payment.Payment;
import com.restaurant.payment.PaymentMethod;

import java.time.LocalDate;

/** A paid order is final: nothing can be changed. */
class PaidState implements OrderState {

    @Override
    public void addItem(Order order, MenuItem item, int quantity) {
        throw new OrderStateException("Cannot add items to paid order " + order.getId());
    }

    @Override
    public void removeItem(Order order, String itemId) {
        throw new OrderStateException("Cannot remove items from paid order " + order.getId());
    }

    @Override
    public Payment pay(Order order, PaymentMethod method, LocalDate date) {
        throw new OrderStateException("Order " + order.getId() + " is already paid");
    }

    @Override
    public void cancel(Order order) {
        throw new OrderStateException("Cannot cancel paid order " + order.getId());
    }

    @Override
    public OrderStatus getStatus() {
        return OrderStatus.PAID;
    }
}
