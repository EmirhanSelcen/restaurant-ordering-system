package edu.restaurant;

/** A payment rule rejected the transaction. */
public class PaymentException extends RestaurantException {
    public PaymentException(String message) { super(message); }
}
