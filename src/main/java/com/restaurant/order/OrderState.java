package com.restaurant.order;

import com.restaurant.model.MenuItem;
import com.restaurant.payment.Payment;
import com.restaurant.payment.PaymentMethod;

import java.time.LocalDate;

/**
 * State pattern: what an order allows depends on its state.
 * Instead of if/else on a status field inside Order,
 * each state class decides what is allowed.
 */
interface OrderState {

    void addItem(Order order, MenuItem item, int quantity);

    void removeItem(Order order, String itemId);

    Payment pay(Order order, PaymentMethod method, LocalDate date);

    void cancel(Order order);

    OrderStatus getStatus();
}
