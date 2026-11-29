package com.restaurant.exception;

import java.time.LocalDate;

/** Thrown when a meal card is used on a weekend (meal cards are valid on weekdays only). */
public class MealCardRestrictionException extends PaymentException {

    public MealCardRestrictionException(LocalDate date) {
        super("Meal card can only be used on weekdays, but payment date is "
                + date + " (" + date.getDayOfWeek() + ")");
    }
}
