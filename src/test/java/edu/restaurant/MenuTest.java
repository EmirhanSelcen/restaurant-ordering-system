package edu.restaurant;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;
import java.math.BigDecimal;
import java.time.YearMonth;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class MenuTest {

private final Menu menu = new Menu();
private final MenuItem food = new MenuItem("f", "Soup", MenuCategory.FOOD, BigDecimal.TEN);
@Test void addItemMakesItRetrievable() { menu.addItem(food); assertSame(food, menu.getItem("f")); }
@Test void addItemRejectsNull() { assertThrows(ValidationException.class, () -> menu.addItem(null)); }
@Test void addItemRejectsDuplicateWithoutReplacingOriginal() {
    menu.addItem(food);
    assertThrows(DuplicateException.class, () -> menu.addItem(new MenuItem("f", "Tea", MenuCategory.DRINK, BigDecimal.ONE)));
    assertSame(food, menu.getItem("f"));
}
@Test void getItemTrimsId() { menu.addItem(food); assertSame(food, menu.getItem(" f ")); }
@Test void getItemRejectsUnknownId() { assertThrows(NotFoundException.class, () -> menu.getItem("missing")); }
@Test void getItemRejectsNullId() { assertThrows(ValidationException.class, () -> menu.getItem(null)); }
@Test void removeItemDeletesExistingItem() { menu.addItem(food); menu.removeItem("f"); assertTrue(menu.getItems().isEmpty()); }
@Test void removeItemRejectsUnknownId() { assertThrows(NotFoundException.class, () -> menu.removeItem("missing")); }
@Test void removeItemRejectsBlankId() { assertThrows(ValidationException.class, () -> menu.removeItem(" ")); }
@Test void getItemsStartsEmpty() { assertTrue(menu.getItems().isEmpty()); }
@Test void getItemsContainsAllCategoriesInInsertionOrder() {
    MenuItem drink = new MenuItem("d", "Tea", MenuCategory.DRINK, BigDecimal.ONE);
    MenuItem dessert = new MenuItem("s", "Cake", MenuCategory.DESSERT, BigDecimal.TEN);
    menu.addItem(food); menu.addItem(drink); menu.addItem(dessert);
    assertEquals(List.of(food, drink, dessert), menu.getItems());
}
@Test void getItemsReturnsImmutableSnapshot() {
    menu.addItem(food); List<MenuItem> snapshot = menu.getItems(); menu.removeItem("f");
    assertThrows(UnsupportedOperationException.class, () -> snapshot.clear());
    assertEquals(List.of(food), snapshot);
}

}
