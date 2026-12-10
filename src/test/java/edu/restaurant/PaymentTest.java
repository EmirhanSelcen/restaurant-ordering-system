package edu.restaurant;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;
import java.math.BigDecimal;
import java.time.YearMonth;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class PaymentTest {

private final BigDecimal ten = new BigDecimal("10.00");
private final YearMonth month = YearMonth.of(2026,12);
@Test void cashReturnsChange() { assertEquals(new BigDecimal("5.00"), new CashPayment(new BigDecimal("15")).pay(ten).change()); }
@Test void cashAcceptsExactTender() { assertEquals(new BigDecimal("0.00"), new CashPayment(ten).pay(ten).change()); }
@Test void cashRejectsInsufficientTender() { assertThrows(PaymentException.class, () -> new CashPayment(BigDecimal.ONE).pay(ten)); }
@Test void cashAllowsZeroTenderButRejectsPositiveBill() { assertThrows(PaymentException.class, () -> new CashPayment(BigDecimal.ZERO).pay(ten)); }
@Test void cashConstructorRejectsNull() { assertThrows(ValidationException.class, () -> new CashPayment(null)); }
@Test void cashConstructorRejectsNegativeTender() { assertThrows(ValidationException.class, () -> new CashPayment(new BigDecimal("-1"))); }
@Test void cashConstructorRejectsFractionalCent() { assertThrows(ValidationException.class, () -> new CashPayment(new BigDecimal("1.001"))); }
@ParameterizedTest @ValueSource(strings={"0", "-1", "1.001"})
void cashRejectsInvalidAmount(String value) { assertThrows(ValidationException.class, () -> new CashPayment(ten).pay(new BigDecimal(value))); }
@Test void cashRejectsNullAmount() { assertThrows(ValidationException.class, () -> new CashPayment(ten).pay(null)); }
@Test void cardAcceptsExpiryMonthAndExactLimit() {
    Payment result = new CardPayment(month, month, ten, true).pay(ten);
    assertAll(() -> assertEquals("CARD", result.method()), () -> assertEquals(ten, result.amount()),
        () -> assertEquals(ten, result.tendered()), () -> assertEquals(new BigDecimal("0.00"), result.change()));
}
@Test void cardAcceptsBeforeExpiryAndBelowLimit() { assertEquals(ten, new CardPayment(month.plusMonths(1), month, new BigDecimal("20"), true).pay(ten).amount()); }
@Test void cardRejectsExpiredCard() { assertThrows(PaymentException.class, () -> new CardPayment(month.minusMonths(1), month, ten, true).pay(ten)); }
@Test void cardRejectsLimitExceeded() { assertThrows(PaymentException.class, () -> new CardPayment(month, month, BigDecimal.ONE, true).pay(ten)); }
@Test void cardRejectsDeclinedAuthorization() { assertThrows(PaymentException.class, () -> new CardPayment(month, month, ten, false).pay(ten)); }
@Test void cardConstructorRejectsNullExpiry() { assertThrows(ValidationException.class, () -> new CardPayment(null, month, ten, true)); }
@Test void cardConstructorRejectsNullPaymentMonth() { assertThrows(ValidationException.class, () -> new CardPayment(month, null, ten, true)); }
@Test void cardConstructorRejectsNullLimit() { assertThrows(ValidationException.class, () -> new CardPayment(month, month, null, true)); }
@ParameterizedTest @ValueSource(strings={"0", "-1", "1.001"})
void cardConstructorRejectsInvalidLimit(String value) { assertThrows(ValidationException.class, () -> new CardPayment(month, month, new BigDecimal(value), true)); }
@ParameterizedTest @ValueSource(strings={"0", "-1", "1.001"})
void cardRejectsInvalidAmount(String value) { assertThrows(ValidationException.class, () -> new CardPayment(month, month, ten, true).pay(new BigDecimal(value))); }
@Test void cardRejectsNullAmount() { assertThrows(ValidationException.class, () -> new CardPayment(month, month, ten, true).pay(null)); }

}
