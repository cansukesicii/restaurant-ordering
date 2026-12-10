package com.restaurant.repository;

import com.restaurant.order.Order;

import java.util.List;
import java.util.Optional;

/**
 * Repository pattern: hides how orders are stored.
 * The service depends on this interface, not on a concrete storage (DIP).
 */
public interface OrderRepository {

    void save(Order order);

    Optional<Order> findById(String orderId);

    List<Order> findAll();
}
