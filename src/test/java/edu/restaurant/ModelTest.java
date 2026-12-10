package edu.restaurant;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;
import java.math.BigDecimal;
import java.time.YearMonth;
import java.util.List;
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
@Test void orderLineComputesSubtotal() { assertEquals(new BigDecimal("7.50"), new OrderLine(item(), 3).subtotal()); }
@Test void orderLineRejectsNullItem() { assertThrows(ValidationException.class, () -> new OrderLine(null, 1)); }
@ParameterizedTest @ValueSource(ints={0,-1})
void orderLineRejectsNonPositiveQuantity(int value) { assertThrows(ValidationException.class, () -> new OrderLine(item(), value)); }
@Test void receiptAcceptsBalancedAmounts() { assertEquals(new BigDecimal("0.50"), new Payment("CASH", new BigDecimal("2.50"), new BigDecimal("3"), new BigDecimal("0.50")).change()); }
@Test void receiptRejectsUnbalancedAmounts() { assertThrows(ValidationException.class, () -> new Payment("CASH", BigDecimal.ONE, BigDecimal.TEN, BigDecimal.ZERO)); }
@Test void receiptRejectsBlankMethod() { assertThrows(ValidationException.class, () -> new Payment(" ", BigDecimal.ONE, BigDecimal.ONE, BigDecimal.ZERO)); }
@Test void receiptRejectsZeroAmount() { assertThrows(ValidationException.class, () -> new Payment("CARD", BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO)); }
@Test void receiptRejectsNegativeTender() { assertThrows(ValidationException.class, () -> new Payment("CASH", BigDecimal.ONE, new BigDecimal("-1"), BigDecimal.ZERO)); }
@Test void receiptRejectsNegativeChange() { assertThrows(ValidationException.class, () -> new Payment("CASH", BigDecimal.ONE, BigDecimal.ONE, new BigDecimal("-1"))); }
private MenuItem item() { return new MenuItem("f", "Soup", MenuCategory.FOOD, new BigDecimal("2.50")); }

}
