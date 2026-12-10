package com.restaurant.service;

import com.restaurant.exception.CardExpiredException;
import com.restaurant.exception.InvalidQuantityException;
import com.restaurant.exception.ItemNotInOrderException;
import com.restaurant.exception.MenuItemNotFoundException;
import com.restaurant.exception.OrderNotFoundException;
import com.restaurant.exception.OrderStateException;
import com.restaurant.exception.ValidationException;
import com.restaurant.model.Customer;
import com.restaurant.model.Drink;
import com.restaurant.model.Food;
import com.restaurant.model.Menu;
import com.restaurant.model.MenuItem;
import com.restaurant.model.Money;
import com.restaurant.order.Order;
import com.restaurant.order.OrderStatus;
import com.restaurant.payment.CashPayment;
import com.restaurant.payment.CreditCardPayment;
import com.restaurant.payment.Payment;
import com.restaurant.repository.InMemoryOrderRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.YearMonth;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class RestaurantServiceTest {

    private static final LocalDateTime NOW = LocalDateTime.of(2026, 11, 25, 12, 0);
    private static final LocalDate TODAY = LocalDate.of(2026, 11, 25);

    private RestaurantService service;
    private Customer customer;
    private MenuItem kofte;
    private MenuItem ayran;

    @BeforeEach
    void setUp() {
        Menu menu = new Menu();
        kofte = new Food("F1", "Kofte", Money.of("200"));
        ayran = new Drink("D1", "Ayran", Money.of("30"));
        menu.addItem(kofte);
        menu.addItem(ayran);
        service = new RestaurantService(menu, new InMemoryOrderRepository(), new SequentialOrderIdGenerator());
        customer = new Customer("C1", "Cansu");
    }

    @Test
    void constructor_withNullDependency_throwsValidationException() {
        assertThrows(ValidationException.class,
                () -> new RestaurantService(null, new InMemoryOrderRepository(), new SequentialOrderIdGenerator()));
    }

    @Test
    void getMenu_returnsAllMenuItems() {
        assertEquals(List.of(kofte, ayran), service.getMenu());
    }

    @Test
    void createOrder_returnsOpenOrderWithGeneratedId() {
        Order order = service.createOrder(customer, NOW);
        assertEquals("ORD-1", order.getId());
        assertEquals(OrderStatus.OPEN, order.getStatus());
    }

    @Test
    void createOrder_withNullCustomer_throwsValidationException() {
        assertThrows(ValidationException.class, () -> service.createOrder(null, NOW));
    }

    @Test
    void getOrder_createdOrder_isFound() {
        Order order = service.createOrder(customer, NOW);
        assertEquals(order, service.getOrder(order.getId()));
    }

    @Test
    void getOrder_unknownId_throwsOrderNotFoundException() {
        assertThrows(OrderNotFoundException.class, () -> service.getOrder("ORD-99"));
    }

    @Test
    void addItemToOrder_validItem_updatesTotal() {
        Order order = service.createOrder(customer, NOW);
        service.addItemToOrder(order.getId(), "F1", 1);
        service.addItemToOrder(order.getId(), "D1", 2);
        assertEquals(Money.of("292"), service.getOrderTotal(order.getId())); // 220 + 72
    }

    @Test
    void addItemToOrder_unknownMenuItem_throwsMenuItemNotFoundException() {
        Order order = service.createOrder(customer, NOW);
        assertThrows(MenuItemNotFoundException.class,
                () -> service.addItemToOrder(order.getId(), "XX", 1));
    }

    @Test
    void addItemToOrder_unknownOrder_throwsOrderNotFoundException() {
        assertThrows(OrderNotFoundException.class, () -> service.addItemToOrder("ORD-99", "F1", 1));
    }

    @Test
    void addItemToOrder_negativeQuantity_throwsInvalidQuantityException() {
        Order order = service.createOrder(customer, NOW);
        assertThrows(InvalidQuantityException.class,
                () -> service.addItemToOrder(order.getId(), "F1", -1));
    }

    @Test
    void removeItemFromOrder_existingItem_updatesTotal() {
        Order order = service.createOrder(customer, NOW);
        service.addItemToOrder(order.getId(), "F1", 1);
        service.addItemToOrder(order.getId(), "D1", 1);
        service.removeItemFromOrder(order.getId(), "F1");
        assertEquals(Money.of("36"), service.getOrderTotal(order.getId()));
    }

    @Test
    void removeItemFromOrder_itemNotInOrder_throwsItemNotInOrderException() {
        Order order = service.createOrder(customer, NOW);
        assertThrows(ItemNotInOrderException.class,
                () -> service.removeItemFromOrder(order.getId(), "F1"));
    }

    @Test
    void getOrderTotal_unknownOrder_throwsOrderNotFoundException() {
        assertThrows(OrderNotFoundException.class, () -> service.getOrderTotal("ORD-99"));
    }

    @Test
    void payOrder_withCash_marksOrderPaidAndReturnsChange() {
        Order order = service.createOrder(customer, NOW);
        service.addItemToOrder(order.getId(), "F1", 1); // 220
        Payment payment = service.payOrder(order.getId(), new CashPayment(Money.of("250")), TODAY);
        assertEquals(Money.of("30"), payment.getChange());
        assertEquals(OrderStatus.PAID, order.getStatus());
    }

    @Test
    void payOrder_withExpiredCard_throwsCardExpiredException() {
        Order order = service.createOrder(customer, NOW);
        service.addItemToOrder(order.getId(), "F1", 1);
        CreditCardPayment expiredCard = new CreditCardPayment(YearMonth.of(2026, 10), Money.of("1000"));
        assertThrows(CardExpiredException.class,
                () -> service.payOrder(order.getId(), expiredCard, TODAY));
    }

    @Test
    void payOrder_unknownOrder_throwsOrderNotFoundException() {
        assertThrows(OrderNotFoundException.class,
                () -> service.payOrder("ORD-99", new CashPayment(Money.of("100")), TODAY));
    }

    @Test
    void cancelOrder_openOrder_marksCancelled() {
        Order order = service.createOrder(customer, NOW);
        service.cancelOrder(order.getId());
        assertEquals(OrderStatus.CANCELLED, order.getStatus());
    }

    @Test
    void cancelOrder_paidOrder_throwsOrderStateException() {
        Order order = service.createOrder(customer, NOW);
        service.addItemToOrder(order.getId(), "F1", 1);
        service.payOrder(order.getId(), new CashPayment(Money.of("300")), TODAY);
        assertThrows(OrderStateException.class, () -> service.cancelOrder(order.getId()));
    }

    @Test
    void cancelOrder_unknownOrder_throwsOrderNotFoundException() {
        assertThrows(OrderNotFoundException.class, () -> service.cancelOrder("ORD-99"));
    }
}
