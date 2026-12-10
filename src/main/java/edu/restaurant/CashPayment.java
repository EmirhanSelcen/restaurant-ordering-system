package edu.restaurant;


import java.math.BigDecimal;

/** Cash must cover the total; overpayment is returned as change. */
public final class CashPayment implements PaymentStrategy {
    private final BigDecimal tendered;

    public CashPayment(BigDecimal tendered) {
        this.tendered = Checks.money(tendered, "Cash tendered", true);
    }

    @Override public Payment pay(BigDecimal amount) {
        BigDecimal total = Checks.money(amount, "Amount", false);
        if (tendered.compareTo(total) < 0) throw new PaymentException("Insufficient cash");
        return new Payment("CASH", total, tendered, tendered.subtract(total));
    }
}
