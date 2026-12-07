package edu.restaurant;


public final class DefaultOrderFactory implements OrderFactory {
    @Override public Order create(String id, Customer customer) { return new Order(id, customer); }
}
