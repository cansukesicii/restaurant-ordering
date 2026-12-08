package com.restaurant.order;

import com.restaurant.exception.EmptyOrderException;
import com.restaurant.model.MenuItem;
import com.restaurant.payment.Payment;
import com.restaurant.payment.PaymentMethod;

import java.time.LocalDate;

/** An open order can be changed, paid or cancelled. */
class OpenState implements OrderState {

    @Override
    public void addItem(Order order, MenuItem item, int quantity) {
        order.addLine(item, quantity);
    }

    @Override
    public void removeItem(Order order, String itemId) {
        order.removeLine(itemId);
    }

    @Override
    public Payment pay(Order order, PaymentMethod method, LocalDate date) {
        if (order.getLines().isEmpty()) {
            throw new EmptyOrderException(order.getId());
        }
        Payment payment = method.pay(order.getTotal(), date);
        order.completePayment(payment);
        return payment;
    }

    @Override
    public void cancel(Order order) {
        order.changeState(new CancelledState());
    }

    @Override
    public OrderStatus getStatus() {
        return OrderStatus.OPEN;
    }
}
