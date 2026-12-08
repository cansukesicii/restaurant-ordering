package com.restaurant.payment;

import com.restaurant.exception.CardExpiredException;
import com.restaurant.exception.CreditLimitExceededException;
import com.restaurant.exception.ValidationException;
import com.restaurant.model.Money;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.YearMonth;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CreditCardPaymentTest {

    private static final YearMonth EXPIRY = YearMonth.of(2027, 5);

    @Test
    void pay_validCard_reducesAvailableLimit() {
        CreditCardPayment card = new CreditCardPayment(EXPIRY, Money.of("1000"));
        card.pay(Money.of("220"), LocalDate.of(2026, 11, 25));
        assertEquals(Money.of("780"), card.getAvailableLimit());
    }

    @Test
    void pay_validCard_givesNoChange() {
        CreditCardPayment card = new CreditCardPayment(EXPIRY, Money.of("1000"));
        Payment payment = card.pay(Money.of("220"), LocalDate.of(2026, 11, 25));
        assertEquals(Money.of("0"), payment.getChange());
        assertEquals("CREDIT_CARD", payment.getMethodName());
    }

    @Test
    void pay_onLastDayOfExpiryMonth_isAccepted() {
        CreditCardPayment card = new CreditCardPayment(EXPIRY, Money.of("1000"));
        Payment payment = card.pay(Money.of("100"), LocalDate.of(2027, 5, 31));
        assertEquals(Money.of("100"), payment.getAmount());
    }

    @Test
    void pay_afterExpiryMonth_throwsCardExpiredException() {
        CreditCardPayment card = new CreditCardPayment(EXPIRY, Money.of("1000"));
        assertThrows(CardExpiredException.class,
                () -> card.pay(Money.of("100"), LocalDate.of(2027, 6, 1)));
    }

    @Test
    void pay_amountAboveLimit_throwsCreditLimitExceededException() {
        CreditCardPayment card = new CreditCardPayment(EXPIRY, Money.of("200"));
        assertThrows(CreditLimitExceededException.class,
                () -> card.pay(Money.of("220"), LocalDate.of(2026, 11, 25)));
    }

    @Test
    void pay_failedPayment_doesNotChangeLimit() {
        CreditCardPayment card = new CreditCardPayment(EXPIRY, Money.of("200"));
        assertThrows(CreditLimitExceededException.class,
                () -> card.pay(Money.of("220"), LocalDate.of(2026, 11, 25)));
        assertEquals(Money.of("200"), card.getAvailableLimit());
    }

    @Test
    void constructor_withNullExpiry_throwsValidationException() {
        assertThrows(ValidationException.class, () -> new CreditCardPayment(null, Money.of("100")));
    }

    @Test
    void constructor_withNegativeLimit_throwsValidationException() {
        assertThrows(ValidationException.class, () -> new CreditCardPayment(EXPIRY, Money.of("-1")));
    }
}
