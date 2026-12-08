package com.restaurant.order;

import com.restaurant.exception.InvalidQuantityException;
import com.restaurant.exception.ItemNotInOrderException;
import com.restaurant.exception.ValidationException;
import com.restaurant.model.Customer;
import com.restaurant.model.MenuItem;
import com.restaurant.model.Money;
import com.restaurant.payment.Payment;
import com.restaurant.payment.PaymentMethod;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * An order of one customer. Public operations are checked by the current state
 * (State pattern), so for example a paid order cannot be changed.
 */
public class Order {

    private final String id;
    private final Customer customer;
    private final LocalDateTime createdAt;
    private final Map<String, OrderLine> lines = new LinkedHashMap<>();
    private OrderState state = new OpenState();
    private Payment payment;

    public Order(String id, Customer customer, LocalDateTime createdAt) {
        if (id == null || id.isBlank()) {
            throw new ValidationException("Order id must not be blank");
        }
        if (customer == null) {
            throw new ValidationException("Order customer must not be null");
        }
        if (createdAt == null) {
            throw new ValidationException("Order creation time must not be null");
        }
        this.id = id;
        this.customer = customer;
        this.createdAt = createdAt;
    }

    // ---------- public operations (delegated to the current state) ----------

    /** Adds an item; if the item is already in the order its quantity is increased. */
    public void addItem(MenuItem item, int quantity) {
        if (item == null) {
            throw new ValidationException("Menu item must not be null");
        }
        if (quantity <= 0) {
            throw new InvalidQuantityException(quantity);
        }
        state.addItem(this, item, quantity);
    }

    /** Removes the whole line of the given item. */
    public void removeItem(String itemId) {
        state.removeItem(this, itemId);
    }

    public Payment pay(PaymentMethod method, LocalDate date) {
        if (method == null) {
            throw new ValidationException("Payment method must not be null");
        }
        return state.pay(this, method, date);
    }

    public void cancel() {
        state.cancel(this);
    }

    // ---------- totals ----------

    public BigDecimal getSubtotal() {
        BigDecimal sum = BigDecimal.ZERO;
        for (OrderLine line : lines.values()) {
            sum = sum.add(line.getSubtotal());
        }
        return Money.round(sum);
    }

    public BigDecimal getTax() {
        BigDecimal sum = BigDecimal.ZERO;
        for (OrderLine line : lines.values()) {
            sum = sum.add(line.getTax());
        }
        return Money.round(sum);
    }

    /** Total to pay = subtotal + tax. */
    public BigDecimal getTotal() {
        return getSubtotal().add(getTax());
    }

    // ---------- package-private helpers used only by the state classes ----------

    void addLine(MenuItem item, int quantity) {
        OrderLine existing = lines.get(item.getId());
        if (existing == null) {
            lines.put(item.getId(), new OrderLine(item, quantity));
        } else {
            lines.put(item.getId(), existing.withAddedQuantity(quantity));
        }
    }

    void removeLine(String itemId) {
        if (!lines.containsKey(itemId)) {
            throw new ItemNotInOrderException(id, itemId);
        }
        lines.remove(itemId);
    }

    void completePayment(Payment payment) {
        this.payment = payment;
        changeState(new PaidState());
    }

    void changeState(OrderState newState) {
        this.state = newState;
    }

    // ---------- getters ----------

    public String getId() {
        return id;
    }

    public Customer getCustomer() {
        return customer;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public OrderStatus getStatus() {
        return state.getStatus();
    }

    public List<OrderLine> getLines() {
        return Collections.unmodifiableList(new ArrayList<>(lines.values()));
    }

    /** Empty until the order is paid. */
    public Optional<Payment> getPayment() {
        return Optional.ofNullable(payment);
    }
}
