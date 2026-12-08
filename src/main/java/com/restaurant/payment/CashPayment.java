package com.restaurant.payment;

import com.restaurant.exception.InsufficientCashException;
import com.restaurant.exception.ValidationException;
import com.restaurant.model.Money;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Cash rule: the customer hands over some cash.
 * It must cover the amount; the difference is returned as change.
 */
public class CashPayment extends AbstractPaymentMethod {

    private final BigDecimal cashGiven;

    public CashPayment(BigDecimal cashGiven) {
        if (cashGiven == null || cashGiven.signum() <= 0) {
            throw new ValidationException("Cash given must be greater than zero");
        }
        this.cashGiven = Money.round(cashGiven);
    }

    @Override
    protected BigDecimal process(BigDecimal amount, LocalDate date) {
        if (cashGiven.compareTo(amount) < 0) {
            throw new InsufficientCashException(cashGiven, amount);
        }
        return cashGiven.subtract(amount);
    }

    @Override
    public String getName() {
        return "CASH";
    }
}
