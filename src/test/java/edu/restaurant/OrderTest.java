package edu.restaurant;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import java.math.BigDecimal;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class OrderTest {

private final Customer customer = new Customer("c", "Ada");
private final MenuItem food = new MenuItem("f", "Soup", MenuCategory.FOOD, new BigDecimal("12.50"));
private final Order order = new Order("o", customer);
@Test void constructorCreatesEmptyOrder() {
    assertAll(() -> assertEquals("o", order.getId()), () -> assertSame(customer, order.getCustomer()),
        () -> assertTrue(order.getLines().isEmpty()));
}
@Test void constructorRejectsBlankId() { assertThrows(ValidationException.class, () -> new Order(" ", customer)); }
@Test void constructorRejectsNullCustomer() { assertThrows(ValidationException.class, () -> new Order("o", null)); }
@Test void addItemSetsQuantity() { order.addItem(food, 2); assertEquals(2, order.getLines().get(0).quantity()); }
@Test void addItemMergesSameItem() { order.addItem(food, 2); order.addItem(food, 3); assertEquals(5, order.getLines().get(0).quantity()); }
@Test void addItemRejectsConflictingSnapshot() { order.addItem(food, 1); assertThrows(ValidationException.class, () -> order.addItem(new MenuItem("f", "Soup", MenuCategory.FOOD, BigDecimal.ONE), 1)); assertEquals(1, order.getLines().get(0).quantity()); }
@Test void addItemRejectsNull() { assertThrows(ValidationException.class, () -> order.addItem(null, 1)); }
@ParameterizedTest @ValueSource(ints={0,-1})
void addItemRejectsNonPositiveQuantity(int quantity) { assertThrows(ValidationException.class, () -> order.addItem(food, quantity)); }
@Test void addItemRejectsOverflowWithoutChangingQuantity() { order.addItem(food, Integer.MAX_VALUE); assertThrows(ValidationException.class, () -> order.addItem(food, 1)); assertEquals(Integer.MAX_VALUE, order.getLines().get(0).quantity()); }
@Test void removeItemRemovesWholeLine() { order.addItem(food, 3); order.removeItem(" f "); assertTrue(order.getLines().isEmpty()); }
@Test void removeItemRejectsUnknownLine() { assertThrows(NotFoundException.class, () -> order.removeItem("missing")); }
@Test void removeItemRejectsNullId() { assertThrows(ValidationException.class, () -> order.removeItem(null)); }
@Test void getTotalOfEmptyOrderIsZero() { assertEquals(new BigDecimal("0.00"), order.getTotal()); }
@Test void getTotalSumsDifferentLinesExactly() { order.addItem(food, 2); order.addItem(new MenuItem("d", "Tea", MenuCategory.DRINK, new BigDecimal("0.10")), 3); assertEquals(new BigDecimal("25.30"), order.getTotal()); }
@Test void getLinesReturnsImmutableSnapshot() {
    order.addItem(food, 1);
    List<OrderLine> snapshot = order.getLines();
    order.removeItem("f");
    assertThrows(UnsupportedOperationException.class, snapshot::clear);
    assertEquals(1, snapshot.size());
}
@Test void catalogRemovalPreservesOrderTotal() {
    Menu menu = new Menu();
    menu.addItem(food);
    order.addItem(menu.getItem("f"), 2);
    menu.removeItem("f");
    assertEquals(new BigDecimal("25.00"), order.getTotal());
}
}
