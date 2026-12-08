package com.restaurant.payment;

import com.restaurant.exception.InsufficientCashException;
import com.restaurant.exception.ValidationException;
import com.restaurant.model.Money;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CashPaymentTest {

    private static final LocalDate DATE = LocalDate.of(2026, 11, 25);

    @Test
    void pay_withMoreCash_returnsChange() {
        Payment payment = new CashPayment(Money.of("300")).pay(Money.of("220"), DATE);
        assertEquals(Money.of("80"), payment.getChange());
        assertEquals("CASH", payment.getMethodName());
    }

    @Test
    void pay_withExactCash_returnsZeroChange() {
        Payment payment = new CashPayment(Money.of("220")).pay(Money.of("220"), DATE);
        assertEquals(Money.of("0"), payment.getChange());
    }

    @Test
    void pay_withLessCash_throwsInsufficientCashException() {
        CashPayment cash = new CashPayment(Money.of("100"));
        assertThrows(InsufficientCashException.class, () -> cash.pay(Money.of("220"), DATE));
    }

    @Test
    void constructor_withZeroCash_throwsValidationException() {
        assertThrows(ValidationException.class, () -> new CashPayment(Money.of("0")));
    }

    @Test
    void pay_withZeroAmount_throwsValidationException() {
        CashPayment cash = new CashPayment(Money.of("100"));
        assertThrows(ValidationException.class, () -> cash.pay(Money.of("0"), DATE));
    }

    @Test
    void pay_withNullDate_throwsValidationException() {
        CashPayment cash = new CashPayment(Money.of("100"));
        assertThrows(ValidationException.class, () -> cash.pay(Money.of("50"), null));
    }
}
