package com.restaurant.payment;

import java.math.BigDecimal;
import java.time.LocalDate;

/** Receipt of a successful payment. Immutable. */
public class Payment {

    private final BigDecimal amount;
    private final String methodName;
    private final LocalDate date;
    private final BigDecimal change;

    public Payment(BigDecimal amount, String methodName, LocalDate date, BigDecimal change) {
        this.amount = amount;
        this.methodName = methodName;
        this.date = date;
        this.change = change;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public String getMethodName() {
        return methodName;
    }

    public LocalDate getDate() {
        return date;
    }

    public BigDecimal getChange() {
        return change;
    }
}
