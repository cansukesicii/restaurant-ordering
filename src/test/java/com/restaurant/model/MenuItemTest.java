package com.restaurant.model;

import com.restaurant.exception.ValidationException;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class MenuItemTest {

    @Test
    void food_priceWithTax_addsTenPercent() {
        MenuItem food = new Food("F1", "Kofte", Money.of("200"));
        assertEquals(Money.of("220"), food.getPriceWithTax());
    }

    @Test
    void drink_priceWithTax_addsTwentyPercent() {
        MenuItem drink = new Drink("D1", "Ayran", Money.of("30"));
        assertEquals(Money.of("36"), drink.getPriceWithTax());
    }

    @Test
    void dessert_priceWithTax_addsTenPercent() {
        MenuItem dessert = new Dessert("S1", "Baklava", Money.of("100"));
        assertEquals(Money.of("110"), dessert.getPriceWithTax());
    }

    @Test
    void eachSubclass_returnsItsOwnCategory() {
        assertEquals(MenuCategory.FOOD, new Food("F1", "Kofte", Money.of("200")).getCategory());
        assertEquals(MenuCategory.DRINK, new Drink("D1", "Ayran", Money.of("30")).getCategory());
        assertEquals(MenuCategory.DESSERT, new Dessert("S1", "Baklava", Money.of("100")).getCategory());
    }

    @Test
    void constructor_withBlankId_throwsValidationException() {
        assertThrows(ValidationException.class, () -> new Food(" ", "Kofte", Money.of("200")));
    }

    @Test
    void constructor_withBlankName_throwsValidationException() {
        assertThrows(ValidationException.class, () -> new Food("F1", "", Money.of("200")));
    }

    @Test
    void constructor_withZeroPrice_throwsValidationException() {
        assertThrows(ValidationException.class, () -> new Drink("D1", "Ayran", BigDecimal.ZERO));
    }

    @Test
    void constructor_withNegativePrice_throwsValidationException() {
        assertThrows(ValidationException.class, () -> new Dessert("S1", "Baklava", Money.of("-5")));
    }

    @Test
    void equals_itemsWithSameId_areEqual() {
        assertEquals(new Food("F1", "Kofte", Money.of("200")), new Food("F1", "Other", Money.of("50")));
    }

    @Test
    void equals_itemsWithDifferentId_areNotEqual() {
        assertNotEquals(new Food("F1", "Kofte", Money.of("200")), new Food("F2", "Kofte", Money.of("200")));
    }
}
