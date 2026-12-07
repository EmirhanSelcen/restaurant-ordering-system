package edu.restaurant;


/** Factory abstraction allows order creation to be replaced in a service test. */
@FunctionalInterface
public interface OrderFactory {
    Order create(String id, Customer customer);
}
