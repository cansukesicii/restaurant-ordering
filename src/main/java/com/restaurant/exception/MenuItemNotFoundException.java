package com.restaurant.exception;

/** Thrown when a menu item id does not exist in the menu. */
public class MenuItemNotFoundException extends NotFoundException {

    public MenuItemNotFoundException(String itemId) {
        super("Menu item not found: " + itemId);
    }
}
