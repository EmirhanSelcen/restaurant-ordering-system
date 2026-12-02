package edu.restaurant;


import java.math.BigDecimal;

final class Checks {
    private Checks() { }
    static <T> T required(T value, String label) {
        if (value == null) throw new ValidationException(label + " is required");
        return value;
    }
    static String text(String value, String label) {
        if (value == null || value.isBlank()) throw new ValidationException(label + " must not be blank");
        return value.trim();
    }
    static BigDecimal money(BigDecimal value, String label, boolean zeroAllowed) {
        required(value, label);
        if (value.signum() < 0 || (!zeroAllowed && value.signum() == 0))
            throw new ValidationException(label + " must be " + (zeroAllowed ? "non-negative" : "positive"));
        try { return value.setScale(2, java.math.RoundingMode.UNNECESSARY); }
        catch (ArithmeticException ex) { throw new ValidationException(label + " must have at most two decimal places"); }
    }
    static int quantity(int value) {
        if (value <= 0) throw new ValidationException("Quantity must be positive");
        return value;
    }
}
