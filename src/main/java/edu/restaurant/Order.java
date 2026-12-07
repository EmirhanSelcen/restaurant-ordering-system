package edu.restaurant;


import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Aggregate owning item quantities and exact monetary totals. */
public final class Order {
    private final String id;
    private final Customer customer;
    private final Map<String, OrderLine> lines = new LinkedHashMap<>();

    public Order(String id, Customer customer) {
        this.id = Checks.text(id, "Order id");
        this.customer = Checks.required(customer, "Customer");
    }

    public void addItem(MenuItem item, int quantity) {
        Checks.required(item, "Menu item");
        Checks.quantity(quantity);
        OrderLine old = lines.get(item.id());
        if (old != null && !old.item().equals(item))
            throw new ValidationException("Conflicting menu item for id: " + item.id());
        long combined = (old == null ? 0L : old.quantity()) + quantity;
        if (combined > Integer.MAX_VALUE) throw new ValidationException("Quantity is too large");
        lines.put(item.id(), new OrderLine(item, (int) combined));
    }

    /** Removes the entire line; partial removal is intentionally not supported. */
    public void removeItem(String itemId) {
        String key = Checks.text(itemId, "Menu item id");
        if (!lines.containsKey(key)) throw new NotFoundException("Order item not found: " + key);
        lines.remove(key);
    }

    public BigDecimal getTotal() {
        return lines.values().stream().map(OrderLine::subtotal).reduce(new BigDecimal("0.00"), BigDecimal::add);
    }

    public String getId() { return id; }
    public Customer getCustomer() { return customer; }
    public List<OrderLine> getLines() { return List.copyOf(lines.values()); }
}
