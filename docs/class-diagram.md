# Restaurant Ordering System - Class Diagram

```mermaid
classDiagram
direction TB
class RestaurantService {
 -Menu menu
 -OrderFactory orderFactory
 -Map orders
 +getMenu() List
 +createOrder(id,customer) Order
 +getOrder(id) Order
}
class Menu {
 -Map items
 +addItem(item)
 +getItem(id) MenuItem
 +removeItem(id)
 +getItems() List
}
class MenuItem {
 <<record>>
 +String id
 +String name
 +MenuCategory category
 +BigDecimal price
}
class Customer {
 <<record>>
 +String id
 +String name
}
class Order {
 -String id
 -Customer customer
 -OrderStatus status
 -Map lines
 -Payment payment
 +addItem(item,quantity)
 +removeItem(itemId)
 +getTotal() BigDecimal
 +pay(strategy) Payment
 +cancel()
 +getLines() List
 +getPayment() Optional
}
class OrderLine {
 <<record>>
 +MenuItem item
 +int quantity
 +subtotal() BigDecimal
}
class Payment {
 <<record>>
 +String method
 +BigDecimal amount
 +BigDecimal tendered
 +BigDecimal change
}
class PaymentStrategy {
 <<interface>>
 +pay(amount) Payment
}
class CashPayment {
 -BigDecimal tendered
 +pay(amount) Payment
}
class CardPayment {
 -YearMonth expiry
 -YearMonth paymentMonth
 -BigDecimal limit
 -boolean approved
 +pay(amount) Payment
}
class OrderFactory {
 <<interface>>
 +create(id,customer) Order
}
class DefaultOrderFactory {
 +create(id,customer) Order
}
class MenuCategory {
 <<enumeration>>
 FOOD
 DRINK
 DESSERT
}
class OrderStatus {
 <<enumeration>>
 OPEN
 PAID
 CANCELLED
}
class Checks {
 <<internal>>
 ~required(value,label)
 ~text(value,label)
 ~money(value,label,zeroAllowed)
 ~quantity(value)
}
RestaurantService --> "1" Menu
RestaurantService o-- "0..*" Order : registers
RestaurantService --> "1" OrderFactory
Menu o-- "0..*" MenuItem
MenuItem --> "1" MenuCategory
Order --> "1" Customer
Order --> "1" OrderStatus
Order *-- "0..*" OrderLine
OrderLine --> "1" MenuItem
Order --> "0..1" Payment
Order ..> PaymentStrategy : uses
PaymentStrategy <|.. CashPayment
PaymentStrategy <|.. CardPayment
PaymentStrategy ..> Payment : returns
OrderFactory <|.. DefaultOrderFactory
DefaultOrderFactory ..> Order : creates
RuntimeException <|-- RestaurantException
RestaurantException <|-- ValidationException
RestaurantException <|-- NotFoundException
RestaurantException <|-- DuplicateException
RestaurantException <|-- OrderStateException
RestaurantException <|-- PaymentException
Checks ..> ValidationException : throws
```
