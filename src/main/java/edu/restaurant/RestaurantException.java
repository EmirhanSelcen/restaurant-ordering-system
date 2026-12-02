package edu.restaurant;


/** Base unchecked exception for rejected restaurant operations. */
public class RestaurantException extends RuntimeException {
    public RestaurantException(String message) { super(message); }
}
