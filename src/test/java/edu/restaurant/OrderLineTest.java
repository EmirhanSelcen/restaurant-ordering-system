package edu.restaurant;

import java.math.BigDecimal;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import static org.junit.jupiter.api.Assertions.*;

class OrderLineTest {
    private final MenuItem item = new MenuItem("f", "Soup", MenuCategory.FOOD, new BigDecimal("2.50"));
    @Test void subtotalMultipliesPriceByQuantity() {
        assertEquals(new BigDecimal("7.50"), new OrderLine(item, 3).subtotal());
    }
    @Test void constructorRejectsNullItem() {
        assertThrows(ValidationException.class, () -> new OrderLine(null, 1));
    }
    @ParameterizedTest @ValueSource(ints={0,-1})
    void constructorRejectsNonPositiveQuantity(int quantity) {
        assertThrows(ValidationException.class, () -> new OrderLine(item, quantity));
    }
}
