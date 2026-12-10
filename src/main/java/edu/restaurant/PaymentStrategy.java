package edu.restaurant;


import java.math.BigDecimal;

/** Implementations return a valid receipt or throw RestaurantException. */
public interface PaymentStrategy {
    Payment pay(BigDecimal amount);
}
