package edu.restaurant;

/** An identifier already exists. */
public class DuplicateException extends RestaurantException {
    public DuplicateException(String message) { super(message); }
}
