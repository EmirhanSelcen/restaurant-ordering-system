package edu.restaurant;

/** Unknown menu item, order, or order line. */
public class NotFoundException extends RestaurantException {
    public NotFoundException(String message) { super(message); }
}
