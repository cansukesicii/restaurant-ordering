package com.restaurant.payment;

import com.restaurant.exception.ValidationException;
import com.restaurant.model.Money;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Template Method pattern: pay() is the fixed algorithm
 * (validate input -> apply method-specific rules -> build receipt).
 * Subclasses only fill in the method-specific step, process().
 */
public abstract class AbstractPaymentMethod implements PaymentMethod {

    @Override
    public final Payment pay(BigDecimal amount, LocalDate date) {
        if (amount == null || amount.signum() <= 0) {
            throw new ValidationException("Payment amount must be greater than zero");
        }
        if (date == null) {
            throw new ValidationException("Payment date must not be null");
        }
        BigDecimal rounded = Money.round(amount);
        BigDecimal change = process(rounded, date);
        return new Payment(rounded, getName(), date, change);
    }

    /**
     * Applies the rules of this payment method.
     * Throws a PaymentException if the payment is not possible.
     *
     * @return the change to give back to the customer (zero if none)
     */
    protected abstract BigDecimal process(BigDecimal amount, LocalDate date);
}
