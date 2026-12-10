package edu.restaurant;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;
import java.math.BigDecimal;
import java.time.YearMonth;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class RestaurantServiceTest {

private final Menu menu = new Menu();
private final Customer customer = new Customer("c", "Ada");
private final RestaurantService service = new RestaurantService(menu, new DefaultOrderFactory());
@Test void constructorRejectsNullMenu() { assertThrows(ValidationException.class, () -> new RestaurantService(null, new DefaultOrderFactory())); }
@Test void constructorRejectsNullFactory() { assertThrows(ValidationException.class, () -> new RestaurantService(menu, null)); }
@Test void getMenuReturnsEmptyCatalog() { assertTrue(service.getMenu().isEmpty()); }
@Test void getMenuReturnsCatalogSnapshot() { MenuItem item = new MenuItem("f", "Soup", MenuCategory.FOOD, BigDecimal.TEN); menu.addItem(item); assertEquals(List.of(item), service.getMenu()); }
@Test void createOrderRegistersTrimmedId() { Order order = service.createOrder(" o ", customer); assertSame(order, service.getOrder("o")); }
@Test void createOrderRejectsDuplicateId() { Order first = service.createOrder("o", customer); assertThrows(DuplicateException.class, () -> service.createOrder(" o ", customer)); assertSame(first, service.getOrder("o")); }
@Test void createOrderRejectsNullCustomer() { assertThrows(ValidationException.class, () -> service.createOrder("o", null)); }
@Test void createOrderRejectsBlankId() { assertThrows(ValidationException.class, () -> service.createOrder(" ", customer)); }
@Test void createOrderUsesInjectedFactory() { boolean[] called = {false}; RestaurantService custom = new RestaurantService(menu, (id,c) -> { called[0] = true; return new Order(id,c); }); custom.createOrder("o", customer); assertTrue(called[0]); }
@Test void createOrderRejectsNullFactoryResult() { RestaurantService custom = new RestaurantService(menu, (id,c) -> null); assertThrows(ValidationException.class, () -> custom.createOrder("o", customer)); assertThrows(NotFoundException.class, () -> custom.getOrder("o")); }
@Test void createOrderRejectsWrongFactoryId() { RestaurantService custom = new RestaurantService(menu, (id,c) -> new Order("wrong", c)); assertThrows(ValidationException.class, () -> custom.createOrder("o", customer)); }
@Test void createOrderRejectsWrongFactoryCustomer() { RestaurantService custom = new RestaurantService(menu, (id,c) -> new Order(id, new Customer("other", "Bob"))); assertThrows(ValidationException.class, () -> custom.createOrder("o", customer)); }
@Test void createOrderRejectsClosedFactoryOrder() { RestaurantService custom = new RestaurantService(menu, (id,c) -> { Order o = new Order(id,c); o.cancel(); return o; }); assertThrows(ValidationException.class, () -> custom.createOrder("o", customer)); }
@Test void createOrderRejectsNonEmptyFactoryOrder() { RestaurantService custom = new RestaurantService(menu, (id,c) -> { Order o = new Order(id,c); o.addItem(new MenuItem("f", "Soup", MenuCategory.FOOD, BigDecimal.ONE),1); return o; }); assertThrows(ValidationException.class, () -> custom.createOrder("o", customer)); }
@Test void getOrderTrimsId() { Order o = service.createOrder("o", customer); assertSame(o, service.getOrder(" o ")); }
@Test void getOrderRejectsUnknownId() { assertThrows(NotFoundException.class, () -> service.getOrder("missing")); }
@Test void getOrderRejectsNullId() { assertThrows(ValidationException.class, () -> service.getOrder(null)); }
@Test void defaultFactoryCreatesRequestedOrder() { Order o = new DefaultOrderFactory().create("o", customer); assertEquals("o", o.getId()); assertSame(customer, o.getCustomer()); }
@Test void defaultFactoryRejectsInvalidId() { assertThrows(ValidationException.class, () -> new DefaultOrderFactory().create(" ", customer)); }
@Test void defaultFactoryRejectsNullCustomer() { assertThrows(ValidationException.class, () -> new DefaultOrderFactory().create("o", null)); }
@Test void fullRestaurantWorkflowPreservesOrderAfterCatalogRemoval() {
    MenuItem soup = new MenuItem("f", "Soup", MenuCategory.FOOD, new BigDecimal("12.50")); menu.addItem(soup);
    Order order = service.createOrder("o", customer); order.addItem(menu.getItem("f"), 2); menu.removeItem("f");
    assertEquals(new BigDecimal("25.00"), order.getTotal());
    assertEquals(new BigDecimal("5.00"), order.pay(new CashPayment(new BigDecimal("30"))).change());
}
@Test void exceptionsHaveClearMessagesAndCommonBase() {
    RestaurantException ex = assertThrows(NotFoundException.class, () -> service.getOrder("unknown"));
    assertEquals("Order not found: unknown", ex.getMessage());
}

}
