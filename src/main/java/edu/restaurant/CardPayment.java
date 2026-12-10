package edu.restaurant;


import java.math.BigDecimal;
import java.time.YearMonth;

/** Simulated card payment: explicit date, expiry, approval and per-payment limit. */
public final class CardPayment implements PaymentStrategy {
    private final YearMonth expiry;
    private final YearMonth paymentMonth;
    private final BigDecimal limit;
    private final boolean approved;

    public CardPayment(YearMonth expiry, YearMonth paymentMonth, BigDecimal limit, boolean approved) {
        this.expiry = Checks.required(expiry, "Expiry month");
        this.paymentMonth = Checks.required(paymentMonth, "Payment month");
        this.limit = Checks.money(limit, "Card limit", false);
        this.approved = approved;
    }

    @Override public Payment pay(BigDecimal amount) {
        BigDecimal total = Checks.money(amount, "Amount", false);
        if (paymentMonth.isAfter(expiry)) throw new PaymentException("Card has expired");
        if (total.compareTo(limit) > 0) throw new PaymentException("Card payment limit exceeded");
        if (!approved) throw new PaymentException("Card authorization declined");
        return new Payment("CARD", total, total, BigDecimal.ZERO);
    }
}
