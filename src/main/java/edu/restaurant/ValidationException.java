package edu.restaurant;

/** Invalid input. */
public class ValidationException extends RestaurantException {
    public ValidationException(String message) { super(message); }
}
