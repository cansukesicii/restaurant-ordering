package com.restaurant.model;

import com.restaurant.exception.DuplicateMenuItemException;
import com.restaurant.exception.MenuItemNotFoundException;
import com.restaurant.exception.ValidationException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MenuTest {

    private Menu menu;
    private MenuItem kofte;
    private MenuItem ayran;
    private MenuItem baklava;

    @BeforeEach
    void setUp() {
        menu = new Menu();
        kofte = new Food("F1", "Kofte", Money.of("200"));
        ayran = new Drink("D1", "Ayran", Money.of("30"));
        baklava = new Dessert("S1", "Baklava", Money.of("100"));
    }

    @Test
    void addItem_newItem_appearsInMenu() {
        menu.addItem(kofte);
        assertEquals(List.of(kofte), menu.getItems());
    }

    @Test
    void addItem_sameIdTwice_throwsDuplicateMenuItemException() {
        menu.addItem(kofte);
        MenuItem sameId = new Food("F1", "Another dish", Money.of("150"));
        assertThrows(DuplicateMenuItemException.class, () -> menu.addItem(sameId));
    }

    @Test
    void addItem_null_throwsValidationException() {
        assertThrows(ValidationException.class, () -> menu.addItem(null));
    }

    @Test
    void findById_existingItem_returnsIt() {
        menu.addItem(ayran);
        assertSame(ayran, menu.findById("D1"));
    }

    @Test
    void findById_unknownId_throwsMenuItemNotFoundException() {
        assertThrows(MenuItemNotFoundException.class, () -> menu.findById("NOPE"));
    }

    @Test
    void getItems_emptyMenu_returnsEmptyList() {
        assertTrue(menu.getItems().isEmpty());
    }

    @Test
    void getItems_returnedList_cannotBeModified() {
        menu.addItem(kofte);
        List<MenuItem> items = menu.getItems();
        assertThrows(UnsupportedOperationException.class, () -> items.add(ayran));
    }

    @Test
    void getItemsByCategory_returnsOnlyThatCategory() {
        menu.addItem(kofte);
        menu.addItem(ayran);
        menu.addItem(baklava);
        assertEquals(List.of(ayran), menu.getItemsByCategory(MenuCategory.DRINK));
    }

    @Test
    void getItemsByCategory_nullCategory_throwsValidationException() {
        assertThrows(ValidationException.class, () -> menu.getItemsByCategory(null));
    }
}
