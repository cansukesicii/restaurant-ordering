package com.restaurant.payment;

import com.restaurant.exception.InsufficientBalanceException;
import com.restaurant.exception.MealCardRestrictionException;
import com.restaurant.exception.ValidationException;
import com.restaurant.model.Money;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class MealCardPaymentTest {

    private static final LocalDate WEDNESDAY = LocalDate.of(2026, 11, 25);
    private static final LocalDate SATURDAY = LocalDate.of(2026, 11, 28);
    private static final LocalDate SUNDAY = LocalDate.of(2026, 11, 29);

    @Test
    void pay_onWeekdayWithEnoughBalance_reducesBalance() {
        MealCardPayment card = new MealCardPayment(Money.of("500"));
        card.pay(Money.of("220"), WEDNESDAY);
        assertEquals(Money.of("280"), card.getBalance());
    }

    @Test
    void pay_onWeekday_givesNoChange() {
        Payment payment = new MealCardPayment(Money.of("500")).pay(Money.of("220"), WEDNESDAY);
        assertEquals(Money.of("0"), payment.getChange());
        assertEquals("MEAL_CARD", payment.getMethodName());
    }

    @Test
    void pay_onSaturday_throwsMealCardRestrictionException() {
        MealCardPayment card = new MealCardPayment(Money.of("500"));
        assertThrows(MealCardRestrictionException.class, () -> card.pay(Money.of("100"), SATURDAY));
    }

    @Test
    void pay_onSunday_throwsMealCardRestrictionException() {
        MealCardPayment card = new MealCardPayment(Money.of("500"));
        assertThrows(MealCardRestrictionException.class, () -> card.pay(Money.of("100"), SUNDAY));
    }

    @Test
    void pay_amountAboveBalance_throwsInsufficientBalanceException() {
        MealCardPayment card = new MealCardPayment(Money.of("100"));
        assertThrows(InsufficientBalanceException.class, () -> card.pay(Money.of("220"), WEDNESDAY));
    }

    @Test
    void constructor_withNegativeBalance_throwsValidationException() {
        assertThrows(ValidationException.class, () -> new MealCardPayment(Money.of("-10")));
    }
}
