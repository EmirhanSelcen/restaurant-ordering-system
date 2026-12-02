package edu.restaurant;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.*;

class ModelTest {

@Test void customerTrimsInput() { assertEquals(new Customer("c", "Ada"), new Customer(" c ", " Ada ")); }
@ParameterizedTest @NullAndEmptySource @ValueSource(strings={" ", "\t"})
void customerRejectsInvalidId(String value) { assertThrows(ValidationException.class, () -> new Customer(value, "Ada")); }
@ParameterizedTest @NullAndEmptySource @ValueSource(strings={" "})
void customerRejectsInvalidName(String value) { assertThrows(ValidationException.class, () -> new Customer("c", value)); }
@Test void menuItemNormalizesPrice() {
    MenuItem item = new MenuItem(" f ", " Soup ", MenuCategory.FOOD, new BigDecimal("12"));
    assertAll(() -> assertEquals("f", item.id()), () -> assertEquals("Soup", item.name()),
        () -> assertEquals(new BigDecimal("12.00"), item.price()));
}
@Test void menuItemRejectsBlankId() { assertThrows(ValidationException.class, () -> new MenuItem(" ", "Soup", MenuCategory.FOOD, BigDecimal.ONE)); }
@Test void menuItemRejectsNullName() { assertThrows(ValidationException.class, () -> new MenuItem("f", null, MenuCategory.FOOD, BigDecimal.ONE)); }
@Test void menuItemRejectsNullCategory() { assertThrows(ValidationException.class, () -> new MenuItem("f", "Soup", null, BigDecimal.ONE)); }
@Test void menuItemRejectsNullPrice() { assertThrows(ValidationException.class, () -> new MenuItem("f", "Soup", MenuCategory.FOOD, null)); }
@ParameterizedTest @ValueSource(strings={"0", "-1", "1.001"})
void menuItemRejectsInvalidPrice(String value) { assertThrows(ValidationException.class, () -> new MenuItem("f", "Soup", MenuCategory.FOOD, new BigDecimal(value))); }
}
