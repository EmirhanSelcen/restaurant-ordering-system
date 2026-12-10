package edu.restaurant;


import java.math.BigDecimal;

/** Receipt deliberately contains no card number or other credentials. */
public record Payment(String method, BigDecimal amount, BigDecimal tendered, BigDecimal change) {
    public Payment {
        method = Checks.text(method, "Payment method");
        amount = Checks.money(amount, "Amount", false);
        tendered = Checks.money(tendered, "Tendered amount", true);
        change = Checks.money(change, "Change", true);
        if (tendered.subtract(change).compareTo(amount) != 0)
            throw new ValidationException("Tendered amount minus change must equal amount");
    }
}
