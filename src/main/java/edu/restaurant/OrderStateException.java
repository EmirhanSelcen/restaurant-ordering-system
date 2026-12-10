package edu.restaurant;

/** The order lifecycle forbids the operation. */
public class OrderStateException extends RestaurantException {
    public OrderStateException(String message) { super(message); }
}
