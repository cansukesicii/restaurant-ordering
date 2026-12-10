package com.restaurant.service;

import com.restaurant.exception.OrderNotFoundException;
import com.restaurant.exception.ValidationException;
import com.restaurant.model.Customer;
import com.restaurant.model.Menu;
import com.restaurant.model.MenuItem;
import com.restaurant.order.Order;
import com.restaurant.payment.Payment;
import com.restaurant.payment.PaymentMethod;
import com.restaurant.repository.OrderRepository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Facade of the system: one entry point for all operations of the brief
 * (get the menu, create an order, add/remove item, pay, get total, cancel).
 * Dependencies are given in the constructor (Dependency Injection),
 * so tests can pass their own repository / id generator.
 */
public class RestaurantService {

    private final Menu menu;
    private final OrderRepository orderRepository;
    private final OrderIdGenerator idGenerator;

    public RestaurantService(Menu menu, OrderRepository orderRepository, OrderIdGenerator idGenerator) {
        if (menu == null || orderRepository == null || idGenerator == null) {
            throw new ValidationException("Service dependencies must not be null");
        }
        this.menu = menu;
        this.orderRepository = orderRepository;
        this.idGenerator = idGenerator;
    }

    public List<MenuItem> getMenu() {
        return menu.getItems();
    }

    public Order createOrder(Customer customer, LocalDateTime createdAt) {
        Order order = new Order(idGenerator.nextId(), customer, createdAt);
        orderRepository.save(order);
        return order;
    }

    public Order getOrder(String orderId) {
        return orderRepository.findById(orderId)
                .orElseThrow(() -> new OrderNotFoundException(orderId));
    }

    public void addItemToOrder(String orderId, String menuItemId, int quantity) {
        Order order = getOrder(orderId);
        MenuItem item = menu.findById(menuItemId);
        order.addItem(item, quantity);
    }

    public void removeItemFromOrder(String orderId, String menuItemId) {
        getOrder(orderId).removeItem(menuItemId);
    }

    public BigDecimal getOrderTotal(String orderId) {
        return getOrder(orderId).getTotal();
    }

    public Payment payOrder(String orderId, PaymentMethod method, LocalDate date) {
        return getOrder(orderId).pay(method, date);
    }

    public void cancelOrder(String orderId) {
        getOrder(orderId).cancel();
    }
}
