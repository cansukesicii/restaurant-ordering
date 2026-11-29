package com.restaurant.exception;

import java.time.LocalDate;
import java.time.YearMonth;

/** Thrown when a credit card is used after its expiry month. */
public class CardExpiredException extends PaymentException {

    public CardExpiredException(YearMonth expiry, LocalDate paymentDate) {
        super("Card expired in " + expiry + ", payment date is " + paymentDate);
    }
}
