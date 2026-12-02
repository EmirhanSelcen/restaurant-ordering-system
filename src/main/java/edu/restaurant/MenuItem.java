package edu.restaurant;


import java.math.BigDecimal;

public record MenuItem(String id, String name, MenuCategory category, BigDecimal price) {
    public MenuItem {
        id = Checks.text(id, "Menu item id");
        name = Checks.text(name, "Menu item name");
        category = Checks.required(category, "Category");
        price = Checks.money(price, "Price", false);
    }
}
