package edu.restaurant;


import java.math.BigDecimal;

/** Immutable order snapshot: later catalog changes cannot change its price. */
public record OrderLine(MenuItem item, int quantity) {
    public OrderLine {
        item = Checks.required(item, "Menu item");
        quantity = Checks.quantity(quantity);
    }

    public BigDecimal subtotal() { return item.price().multiply(BigDecimal.valueOf(quantity)); }
}
