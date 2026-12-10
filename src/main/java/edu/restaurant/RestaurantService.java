package edu.restaurant;


import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Application facade; order rules stay in Order and payment rules in strategies. */
public final class RestaurantService {
    private final Menu menu;
    private final OrderFactory orderFactory;
    private final Map<String, Order> orders = new LinkedHashMap<>();

    public RestaurantService(Menu menu, OrderFactory orderFactory) {
        this.menu = Checks.required(menu, "Menu");
        this.orderFactory = Checks.required(orderFactory, "Order factory");
    }

    public List<MenuItem> getMenu() { return menu.getItems(); }

    public Order createOrder(String id, Customer customer) {
        String key = Checks.text(id, "Order id");
        Checks.required(customer, "Customer");
        if (orders.containsKey(key)) throw new DuplicateException("Order already exists: " + key);
        Order order = orderFactory.create(key, customer);
        if (order == null || !key.equals(order.getId()) || !customer.equals(order.getCustomer())
                || order.getStatus() != OrderStatus.OPEN || !order.getLines().isEmpty())
            throw new ValidationException("Factory must return a new empty OPEN order with requested identity");
        orders.put(key, order);
        return order;
    }

    public Order getOrder(String id) {
        String key = Checks.text(id, "Order id");
        Order order = orders.get(key);
        if (order == null) throw new NotFoundException("Order not found: " + key);
        return order;
    }
}
