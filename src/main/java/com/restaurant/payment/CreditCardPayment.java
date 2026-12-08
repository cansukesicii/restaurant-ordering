package com.restaurant.payment;

import com.restaurant.exception.CardExpiredException;
import com.restaurant.exception.CreditLimitExceededException;
import com.restaurant.exception.ValidationException;
import com.restaurant.model.Money;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;

/**
 * Credit card rules:
 * - the card must not be expired on the payment date (valid until the end of its expiry month),
 * - the amount must not exceed the available limit; a successful payment reduces the limit,
 * - no change is given.
 */
public class CreditCardPayment extends AbstractPaymentMethod {

    private final YearMonth expiry;
    private BigDecimal availableLimit;

    public CreditCardPayment(YearMonth expiry, BigDecimal limit) {
        if (expiry == null) {
            throw new ValidationException("Card expiry must not be null");
        }
        if (limit == null || limit.signum() < 0) {
            throw new ValidationException("Card limit must not be negative");
        }
        this.expiry = expiry;
        this.availableLimit = Money.round(limit);
    }

    @Override
    protected BigDecimal process(BigDecimal amount, LocalDate date) {
        if (YearMonth.from(date).isAfter(expiry)) {
            throw new CardExpiredException(expiry, date);
        }
        if (amount.compareTo(availableLimit) > 0) {
            throw new CreditLimitExceededException(amount, availableLimit);
        }
        availableLimit = availableLimit.subtract(amount);
        return Money.of("0");
    }

    public BigDecimal getAvailableLimit() {
        return availableLimit;
    }

    @Override
    public String getName() {
        return "CREDIT_CARD";
    }
}
