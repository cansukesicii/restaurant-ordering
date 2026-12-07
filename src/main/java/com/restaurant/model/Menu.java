package com.restaurant.model;

import com.restaurant.exception.DuplicateMenuItemException;
import com.restaurant.exception.MenuItemNotFoundException;
import com.restaurant.exception.ValidationException;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** The restaurant's menu. Keeps items in the order they were added. */
public class Menu {

    private final Map<String, MenuItem> items = new LinkedHashMap<>();

    public void addItem(MenuItem item) {
        if (item == null) {
            throw new ValidationException("Menu item must not be null");
        }
        if (items.containsKey(item.getId())) {
            throw new DuplicateMenuItemException(item.getId());
        }
        items.put(item.getId(), item);
    }

    public MenuItem findById(String itemId) {
        MenuItem item = items.get(itemId);
        if (item == null) {
            throw new MenuItemNotFoundException(itemId);
        }
        return item;
    }

    /** Returns a read-only copy of all items. */
    public List<MenuItem> getItems() {
        return Collections.unmodifiableList(new ArrayList<>(items.values()));
    }

    public List<MenuItem> getItemsByCategory(MenuCategory category) {
        if (category == null) {
            throw new ValidationException("Menu category must not be null");
        }
        List<MenuItem> result = new ArrayList<>();
        for (MenuItem item : items.values()) {
            if (item.getCategory() == category) {
                result.add(item);
            }
        }
        return Collections.unmodifiableList(result);
    }
}
