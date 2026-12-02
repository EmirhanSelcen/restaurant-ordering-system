package edu.restaurant;


public record Customer(String id, String name) {
    public Customer {
        id = Checks.text(id, "Customer id");
        name = Checks.text(name, "Customer name");
    }
}
