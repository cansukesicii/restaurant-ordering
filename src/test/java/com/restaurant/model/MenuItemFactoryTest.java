package com.restaurant.model;

import com.restaurant.exception.ValidationException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MenuItemFactoryTest {

    @Test
    void create_withFoodCategory_returnsFood() {
        MenuItem item = MenuItemFactory.create(MenuCategory.FOOD, "F1", "Kofte", Money.of("200"));
        assertTrue(item instanceof Food);
    }

    @Test
    void create_withDrinkCategory_returnsDrink() {
        MenuItem item = MenuItemFactory.create(MenuCategory.DRINK, "D1", "Ayran", Money.of("30"));
        assertTrue(item instanceof Drink);
    }

    @Test
    void create_withDessertCategory_returnsDessert() {
        MenuItem item = MenuItemFactory.create(MenuCategory.DESSERT, "S1", "Baklava", Money.of("100"));
        assertTrue(item instanceof Dessert);
    }

    @Test
    void create_keepsGivenIdNameAndPrice() {
        MenuItem item = MenuItemFactory.create(MenuCategory.FOOD, "F1", "Kofte", Money.of("200"));
        assertEquals("F1", item.getId());
        assertEquals("Kofte", item.getName());
        assertEquals(Money.of("200"), item.getPrice());
    }

    @Test
    void create_withNullCategory_throwsValidationException() {
        assertThrows(ValidationException.class,
                () -> MenuItemFactory.create(null, "X1", "Unknown", Money.of("10")));
    }

    @Test
    void create_withInvalidPrice_throwsValidationException() {
        assertThrows(ValidationException.class,
                () -> MenuItemFactory.create(MenuCategory.FOOD, "F1", "Kofte", Money.of("0")));
    }
}
