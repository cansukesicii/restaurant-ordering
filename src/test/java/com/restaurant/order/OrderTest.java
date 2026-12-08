package com.restaurant.order;

import com.restaurant.exception.EmptyOrderException;
import com.restaurant.exception.InsufficientCashException;
import com.restaurant.exception.InvalidQuantityException;
import com.restaurant.exception.ItemNotInOrderException;
import com.restaurant.exception.OrderStateException;
import com.restaurant.exception.ValidationException;
import com.restaurant.model.Customer;
import com.restaurant.model.Dessert;
import com.restaurant.model.Drink;
import com.restaurant.model.Food;
import com.restaurant.model.MenuItem;
import com.restaurant.model.Money;
import com.restaurant.payment.CashPayment;
import com.restaurant.payment.Payment;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class OrderTest {

    private static final LocalDateTime CREATED = LocalDateTime.of(2026, 11, 25, 12, 30);
    private static final LocalDate PAY_DATE = LocalDate.of(2026, 11, 25);

    private Order order;
    private MenuItem kofte;
    private MenuItem ayran;
    private MenuItem baklava;

    @BeforeEach
    void setUp() {
        order = new Order("ORD-1", new Customer("C1", "Cansu"), CREATED);
        kofte = new Food("F1", "Kofte", Money.of("200"));
        ayran = new Drink("D1", "Ayran", Money.of("30"));
        baklava = new Dessert("S1", "Baklava", Money.of("100"));
    }

    // ---------- creation ----------

    @Test
    void newOrder_isOpenAndEmpty() {
        assertEquals(OrderStatus.OPEN, order.getStatus());
        assertTrue(order.getLines().isEmpty());
        assertFalse(order.getPayment().isPresent());
    }

    @Test
    void constructor_withNullCustomer_throwsValidationException() {
        assertThrows(ValidationException.class, () -> new Order("ORD-1", null, CREATED));
    }

    @Test
    void constructor_withNullDate_throwsValidationException() {
        assertThrows(ValidationException.class,
                () -> new Order("ORD-1", new Customer("C1", "Cansu"), null));
    }

    // ---------- addItem ----------

    @Test
    void addItem_newItem_createsLine() {
        order.addItem(kofte, 2);
        assertEquals(1, order.getLines().size());
        assertEquals(2, order.getLines().get(0).getQuantity());
    }

    @Test
    void addItem_sameItemTwice_increasesQuantity() {
        order.addItem(ayran, 1);
        order.addItem(ayran, 2);
        assertEquals(1, order.getLines().size());
        assertEquals(3, order.getLines().get(0).getQuantity());
    }

    @Test
    void addItem_zeroQuantity_throwsInvalidQuantityException() {
        assertThrows(InvalidQuantityException.class, () -> order.addItem(kofte, 0));
    }

    @Test
    void addItem_nullItem_throwsValidationException() {
        assertThrows(ValidationException.class, () -> order.addItem(null, 1));
    }

    @Test
    void addItem_toPaidOrder_throwsOrderStateException() {
        order.addItem(kofte, 1);
        order.pay(new CashPayment(Money.of("500")), PAY_DATE);
        assertThrows(OrderStateException.class, () -> order.addItem(ayran, 1));
    }

    @Test
    void addItem_toCancelledOrder_throwsOrderStateException() {
        order.cancel();
        assertThrows(OrderStateException.class, () -> order.addItem(ayran, 1));
    }

    // ---------- removeItem ----------

    @Test
    void removeItem_existingItem_removesLine() {
        order.addItem(kofte, 1);
        order.addItem(ayran, 1);
        order.removeItem("F1");
        assertEquals(1, order.getLines().size());
        assertEquals(ayran, order.getLines().get(0).getItem());
    }

    @Test
    void removeItem_itemNotInOrder_throwsItemNotInOrderException() {
        assertThrows(ItemNotInOrderException.class, () -> order.removeItem("F1"));
    }

    @Test
    void removeItem_fromPaidOrder_throwsOrderStateException() {
        order.addItem(kofte, 1);
        order.pay(new CashPayment(Money.of("500")), PAY_DATE);
        assertThrows(OrderStateException.class, () -> order.removeItem("F1"));
    }

    @Test
    void removeItem_fromCancelledOrder_throwsOrderStateException() {
        order.addItem(kofte, 1);
        order.cancel();
        assertThrows(OrderStateException.class, () -> order.removeItem("F1"));
    }

    // ---------- totals ----------

    @Test
    void getTotal_emptyOrder_isZero() {
        assertEquals(Money.of("0"), order.getTotal());
    }

    @Test
    void getTotal_mixedItems_isSubtotalPlusTaxOfEachCategory() {
        order.addItem(kofte, 2);   // 400 + 40 tax
        order.addItem(ayran, 1);   //  30 +  6 tax
        order.addItem(baklava, 1); // 100 + 10 tax
        assertEquals(Money.of("530"), order.getSubtotal());
        assertEquals(Money.of("56"), order.getTax());
        assertEquals(Money.of("586"), order.getTotal());
    }

    @Test
    void getTotal_afterRemovingItem_isRecalculated() {
        order.addItem(kofte, 1);
        order.addItem(ayran, 1);
        order.removeItem("F1");
        assertEquals(Money.of("36"), order.getTotal());
    }

    // ---------- pay ----------

    @Test
    void pay_openOrder_changesStatusToPaidAndStoresPayment() {
        order.addItem(kofte, 1); // total 220
        Payment payment = order.pay(new CashPayment(Money.of("250")), PAY_DATE);
        assertEquals(OrderStatus.PAID, order.getStatus());
        assertEquals(Money.of("220"), payment.getAmount());
        assertEquals(payment, order.getPayment().get());
    }

    @Test
    void pay_emptyOrder_throwsEmptyOrderException() {
        assertThrows(EmptyOrderException.class,
                () -> order.pay(new CashPayment(Money.of("100")), PAY_DATE));
    }

    @Test
    void pay_alreadyPaidOrder_throwsOrderStateException() {
        order.addItem(kofte, 1);
        order.pay(new CashPayment(Money.of("500")), PAY_DATE);
        assertThrows(OrderStateException.class,
                () -> order.pay(new CashPayment(Money.of("500")), PAY_DATE));
    }

    @Test
    void pay_cancelledOrder_throwsOrderStateException() {
        order.addItem(kofte, 1);
        order.cancel();
        assertThrows(OrderStateException.class,
                () -> order.pay(new CashPayment(Money.of("500")), PAY_DATE));
    }

    @Test
    void pay_nullMethod_throwsValidationException() {
        order.addItem(kofte, 1);
        assertThrows(ValidationException.class, () -> order.pay(null, PAY_DATE));
    }

    @Test
    void pay_failedPayment_leavesOrderOpen() {
        order.addItem(kofte, 1); // total 220
        assertThrows(InsufficientCashException.class,
                () -> order.pay(new CashPayment(Money.of("100")), PAY_DATE));
        assertEquals(OrderStatus.OPEN, order.getStatus());
    }

    // ---------- cancel ----------

    @Test
    void cancel_openOrder_changesStatusToCancelled() {
        order.cancel();
        assertEquals(OrderStatus.CANCELLED, order.getStatus());
    }

    @Test
    void cancel_paidOrder_throwsOrderStateException() {
        order.addItem(kofte, 1);
        order.pay(new CashPayment(Money.of("500")), PAY_DATE);
        assertThrows(OrderStateException.class, () -> order.cancel());
    }

    @Test
    void cancel_alreadyCancelledOrder_throwsOrderStateException() {
        order.cancel();
        assertThrows(OrderStateException.class, () -> order.cancel());
    }
}
