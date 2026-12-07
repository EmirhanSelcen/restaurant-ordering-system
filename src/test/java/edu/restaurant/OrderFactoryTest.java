package edu.restaurant;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class OrderFactoryTest {
    private final OrderFactory factory = new DefaultOrderFactory();
    private final Customer customer = new Customer("c", "Ada");
    @Test void createReturnsRequestedEmptyOrder() {
        Order order = factory.create("o", customer);
        assertAll(() -> assertEquals("o", order.getId()), () -> assertSame(customer, order.getCustomer()),
            () -> assertTrue(order.getLines().isEmpty()));
    }
    @Test void createRejectsBlankId() {
        assertThrows(ValidationException.class, () -> factory.create(" ", customer));
    }
    @Test void createRejectsNullCustomer() {
        assertThrows(ValidationException.class, () -> factory.create("o", null));
    }
}
