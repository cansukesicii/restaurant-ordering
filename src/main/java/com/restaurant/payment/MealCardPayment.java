package com.restaurant.payment;

import com.restaurant.exception.InsufficientBalanceException;
import com.restaurant.exception.MealCardRestrictionException;
import com.restaurant.exception.ValidationException;
import com.restaurant.model.Money;

import java.math.BigDecimal;
import java.time.DayOfWeek;
import java.time.LocalDate;

/**
 * Meal card (yemek kartı) rules:
 * - only valid on weekdays (Monday-Friday),
 * - the balance must cover the amount; a successful payment reduces the balance,
 * - no change is given.
 */
public class MealCardPayment extends AbstractPaymentMethod {

    private BigDecimal balance;

    public MealCardPayment(BigDecimal balance) {
        if (balance == null || balance.signum() < 0) {
            throw new ValidationException("Meal card balance must not be negative");
        }
        this.balance = Money.round(balance);
    }

    @Override
    protected BigDecimal process(BigDecimal amount, LocalDate date) {
        DayOfWeek day = date.getDayOfWeek();
        if (day == DayOfWeek.SATURDAY || day == DayOfWeek.SUNDAY) {
            throw new MealCardRestrictionException(date);
        }
        if (amount.compareTo(balance) > 0) {
            throw new InsufficientBalanceException(amount, balance);
        }
        balance = balance.subtract(amount);
        return Money.of("0");
    }

    public BigDecimal getBalance() {
        return balance;
    }

    @Override
    public String getName() {
        return "MEAL_CARD";
    }
}
