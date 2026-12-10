# Public domain API test mapping

Every mutating or validating public operation has successful and rejected cases. Constructors validate invariants. Pure accessors and calculations do not invent failure cases for states that cannot exist through the public API. Test names below can be located directly in src/test/java/edu/restaurant.

| API | Success test | Failure test or rationale |
| --- | --- | --- |
| Customer constructor | customerTrimsInput | customerRejectsInvalidId / customerRejectsInvalidName |
| MenuItem constructor | menuItemNormalizesPrice | menuItemRejectsInvalidPrice, null category/name/price and blank id |
| OrderLine constructor/subtotal | orderLineComputesSubtotal | orderLineRejectsNullItem / orderLineRejectsNonPositiveQuantity; subtotal is total over valid inputs |
| Payment constructor | receiptAcceptsBalancedAmounts | receiptRejectsUnbalancedAmounts and invalid monetary fields |
| Menu.addItem | addItemMakesItRetrievable | addItemRejectsNull / addItemRejectsDuplicateWithoutReplacingOriginal |
| Menu.getItem | getItemTrimsId | getItemRejectsUnknownId / getItemRejectsNullId |
| Menu.removeItem | removeItemDeletesExistingItem | removeItemRejectsUnknownId / removeItemRejectsBlankId |
| Menu.getItems | getItemsStartsEmpty / getItemsContainsAllCategoriesInInsertionOrder | no invalid argument or state; immutable snapshot tested |
| Order constructor | constructorCreatesEmptyOpenOrder | constructorRejectsBlankId / constructorRejectsNullCustomer |
| Order.addItem | addItemSetsQuantity / addItemMergesSameItem | null, non-positive, overflow, conflict, paid and cancelled cases |
| Order.removeItem | removeItemRemovesWholeLine | unknown, null, paid and cancelled cases |
| Order.getTotal | getTotalOfEmptyOrderIsZero / getTotalSumsDifferentLinesExactly | total is defined for all valid states; cancelled audit total tested |
| Order.pay | payWithCashStoresReceiptAndChangesStatus / payWithCardChangesStatus | empty, null strategy, insufficient funds, bad receipts and terminal states |
| Order.cancel | cancelChangesStatusAndKeepsLinesForAudit / cancelAllowsEmptyOrder | paidOrderRejectsCancel / cancelRejectsAlreadyCancelledOrder |
| CashPayment constructor/pay | cashAcceptsExactTender / cashReturnsChange | invalid tender/amount and insufficient cash |
| CardPayment constructor/pay | cardAcceptsExpiryMonthAndExactLimit / cardAcceptsBeforeExpiryAndBelowLimit | missing fields, invalid limit/amount, expiry, exceeded limit and declined approval |
| DefaultOrderFactory.create | defaultFactoryCreatesRequestedOrder | defaultFactoryRejectsInvalidId / defaultFactoryRejectsNullCustomer |
| RestaurantService constructor | service fixture initialization | constructorRejectsNullMenu / constructorRejectsNullFactory |
| RestaurantService.getMenu | getMenuReturnsEmptyCatalog / getMenuReturnsCatalogSnapshot | pure catalog accessor; no domain failure path |
| RestaurantService.createOrder | createOrderRegistersTrimmedId / createOrderUsesInjectedFactory | duplicate, invalid input and invalid factory results |
| RestaurantService.getOrder | getOrderTrimsId | getOrderRejectsUnknownId / getOrderRejectsNullId |
| Basic getters/record accessors | asserted in relevant behavioral tests | excluded by assignment's basic getter exception |
| PaymentStrategy / OrderFactory interfaces | implementation tests and injected collaborators | interface contracts exercised via concrete implementations |

Exception assertions: ValidationException (model validation), NotFoundException (unknown menu/order/line), DuplicateException (catalog/order duplicate), OrderStateException (terminal/empty order), PaymentException (cash/card/receipt rejection). These are also instances of RestaurantException; exceptionsHaveClearMessagesAndCommonBase checks the inherited base type and a clear message. The base is a shared category, not a separate business failure to throw directly.

Additional focused regression suites: OrderFactoryTest checks factory creation and invalid arguments; OrderLineTest checks subtotals and invalid constructor inputs.
