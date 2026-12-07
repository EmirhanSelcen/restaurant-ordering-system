package edu.restaurant;


import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Catalog; returned lists are immutable snapshots. */
public class Menu {
    private final Map<String, MenuItem> items = new LinkedHashMap<>();

    public void addItem(MenuItem item) {
        Checks.required(item, "Menu item");
        if (items.containsKey(item.id())) throw new DuplicateException("Menu item already exists: " + item.id());
        items.put(item.id(), item);
    }

    public MenuItem getItem(String id) {
        String key = Checks.text(id, "Menu item id");
        MenuItem item = items.get(key);
        if (item == null) throw new NotFoundException("Menu item not found: " + key);
        return item;
    }

    public void removeItem(String id) {
        MenuItem item = getItem(id);
        items.remove(item.id());
    }

    public List<MenuItem> getItems() { return List.copyOf(items.values()); }
}
