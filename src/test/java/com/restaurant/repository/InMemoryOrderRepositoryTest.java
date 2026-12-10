package com.restaurant.repository;

import com.restaurant.exception.ValidationException;
import com.restaurant.model.Customer;
import com.restaurant.order.Order;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

class InMemoryOrderRepositoryTest {

    private InMemoryOrderRepository repository;
    private Order order;

    @BeforeEach
    void setUp() {
        repository = new InMemoryOrderRepository();
        order = new Order("ORD-1", new Customer("C1", "Cansu"), LocalDateTime.of(2026, 11, 25, 12, 0));
    }

    @Test
    void save_thenFindById_returnsSameOrder() {
        repository.save(order);
        assertSame(order, repository.findById("ORD-1").get());
    }

    @Test
    void findById_unknownId_returnsEmpty() {
        assertFalse(repository.findById("ORD-99").isPresent());
    }

    @Test
    void findAll_returnsAllSavedOrders() {
        Order second = new Order("ORD-2", new Customer("C2", "Ali"), LocalDateTime.of(2026, 11, 25, 13, 0));
        repository.save(order);
        repository.save(second);
        assertEquals(List.of(order, second), repository.findAll());
    }

    @Test
    void save_null_throwsValidationException() {
        assertThrows(ValidationException.class, () -> repository.save(null));
    }
}
