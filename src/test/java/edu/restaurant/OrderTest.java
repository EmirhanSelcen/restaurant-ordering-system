package edu.restaurant;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;
import java.math.BigDecimal;
import java.time.YearMonth;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class OrderTest {

private final Customer customer = new Customer("c", "Ada");
private final MenuItem food = new MenuItem("f", "Soup", MenuCategory.FOOD, new BigDecimal("12.50"));
private final Order order = new Order("o", customer);
@Test void constructorCreatesEmptyOpenOrder() { assertAll(() -> assertEquals(OrderStatus.OPEN, order.getStatus()), () -> assertTrue(order.getLines().isEmpty()), () -> assertTrue(order.getPayment().isEmpty())); }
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
@Test void payWithCashStoresReceiptAndChangesStatus() { order.addItem(food, 1); Payment payment = order.pay(new CashPayment(new BigDecimal("20"))); assertEquals(OrderStatus.PAID, order.getStatus()); assertSame(payment, order.getPayment().orElseThrow()); }
@Test void payWithCardChangesStatus() { order.addItem(food, 1); order.pay(new CardPayment(YearMonth.of(2027,1), YearMonth.of(2026,12), new BigDecimal("100"), true)); assertEquals(OrderStatus.PAID, order.getStatus()); }
@Test void payRejectsEmptyOrder() { assertThrows(OrderStateException.class, () -> order.pay(new CashPayment(BigDecimal.TEN))); }
@Test void payRejectsNullStrategy() { order.addItem(food, 1); assertThrows(ValidationException.class, () -> order.pay(null)); }
@Test void failedPaymentPreservesOpenStateAndAllowsRetry() { order.addItem(food, 1); assertThrows(PaymentException.class, () -> order.pay(new CashPayment(BigDecimal.ONE))); assertEquals(OrderStatus.OPEN, order.getStatus()); assertTrue(order.getPayment().isEmpty()); order.pay(new CashPayment(new BigDecimal("20"))); assertEquals(OrderStatus.PAID, order.getStatus()); }
@Test void payRejectsNullReceipt() { order.addItem(food, 1); assertThrows(PaymentException.class, () -> order.pay(amount -> null)); assertEquals(OrderStatus.OPEN, order.getStatus()); }
@Test void payRejectsWrongReceiptAmount() { order.addItem(food, 1); assertThrows(PaymentException.class, () -> order.pay(amount -> new Payment("FAKE", BigDecimal.ONE, BigDecimal.ONE, BigDecimal.ZERO))); assertTrue(order.getPayment().isEmpty()); }
@Test void cancelChangesStatusAndKeepsLinesForAudit() { order.addItem(food, 1); order.cancel(); assertEquals(OrderStatus.CANCELLED, order.getStatus()); assertEquals(new BigDecimal("12.50"), order.getTotal()); }
@Test void cancelAllowsEmptyOrder() { order.cancel(); assertEquals(OrderStatus.CANCELLED, order.getStatus()); }
@Test void cancelRejectsAlreadyCancelledOrder() { order.cancel(); assertThrows(OrderStateException.class, order::cancel); }
@Test void cancelledOrderRejectsAdd() { order.cancel(); assertThrows(OrderStateException.class, () -> order.addItem(food, 1)); }
@Test void cancelledOrderRejectsRemove() { order.cancel(); assertThrows(OrderStateException.class, () -> order.removeItem("f")); }
@Test void cancelledOrderRejectsPay() { order.cancel(); assertThrows(OrderStateException.class, () -> order.pay(new CashPayment(BigDecimal.TEN))); }
@Test void paidOrderRejectsAdd() { paid(); assertThrows(OrderStateException.class, () -> order.addItem(food, 1)); }
@Test void paidOrderRejectsRemove() { paid(); assertThrows(OrderStateException.class, () -> order.removeItem("f")); }
@Test void paidOrderRejectsSecondPayment() { paid(); assertThrows(OrderStateException.class, () -> order.pay(new CashPayment(new BigDecimal("20")))); }
@Test void paidOrderRejectsCancel() { paid(); assertThrows(OrderStateException.class, order::cancel); }
@Test void getLinesReturnsImmutableSnapshot() { order.addItem(food, 1); List<OrderLine> snapshot = order.getLines(); order.removeItem("f"); assertThrows(UnsupportedOperationException.class, snapshot::clear); assertEquals(1, snapshot.size()); }
private void paid() { order.addItem(food, 1); order.pay(new CashPayment(new BigDecimal("20"))); }

}
