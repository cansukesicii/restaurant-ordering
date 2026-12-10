# Restaurant Ordering – Advanced OOP Final Project

Java classes and JUnit 5 tests for the orders of a small restaurant.
There is no `main` method and no user interface: the tests are the only way the code runs.

## Run the tests

Requirements: JDK 17+ and Maven.

```bash
mvn test
```

In IntelliJ IDEA: open the folder as a Maven project, right-click `src/test/java` → **Run 'All Tests'**.

## Packages

| Package | Contents |
|---|---|
| `model` | `MenuItem` (abstract) → `Food`, `Drink`, `Dessert`; `MenuItemFactory`; `Menu`; `Customer`; `Money` |
| `order` | `Order`, `OrderLine`, `OrderStatus`, `OrderState` → `OpenState`, `PaidState`, `CancelledState` |
| `payment` | `PaymentMethod` → `AbstractPaymentMethod` → `CashPayment`, `CreditCardPayment`, `MealCardPayment`; `Payment` (receipt) |
| `repository` | `OrderRepository`, `InMemoryOrderRepository` |
| `service` | `RestaurantService` (facade), `OrderIdGenerator`, `SequentialOrderIdGenerator` |
| `exception` | `RestaurantException` hierarchy |

## Rules

- Tax: food 10%, drink 20%, dessert 10%. Order total = subtotal + tax.
- An order is **OPEN → PAID** or **OPEN → CANCELLED**. Paid and cancelled orders cannot be changed.
- An empty order cannot be paid. A failed payment leaves the order open.
- **Cash:** cash given must cover the total; change is returned.
- **Credit card:** must not be expired on the payment date; the amount must not exceed the available limit; no change.
- **Meal card:** weekdays only; balance must cover the total; no change.
- All dates are passed as parameters; the system clock is never read.

## Design patterns

| Pattern | Where |
|---|---|
| Strategy | `PaymentMethod` and its implementations |
| Template Method | `AbstractPaymentMethod.pay()` → `process()` |
| State | `OrderState` with `OpenState`, `PaidState`, `CancelledState` |
| Factory | `MenuItemFactory.create(...)` |
| Repository | `OrderRepository` / `InMemoryOrderRepository` |
| Facade | `RestaurantService` |

## Exception hierarchy (all unchecked)

```
RestaurantException (abstract)
├── ValidationException
│   └── InvalidQuantityException
├── NotFoundException (abstract)
│   ├── MenuItemNotFoundException
│   ├── OrderNotFoundException
│   └── ItemNotInOrderException
├── DuplicateMenuItemException
├── OrderStateException
│   └── EmptyOrderException
└── PaymentException (abstract)
    ├── InsufficientCashException
    ├── CardExpiredException
    ├── CreditLimitExceededException
    ├── InsufficientBalanceException
    └── MealCardRestrictionException
```

## UML class diagram

```mermaid
classDiagram
    class MenuItem {
        <<abstract>>
        -String id
        -String name
        -BigDecimal price
        +getCategory() MenuCategory*
        +getTaxRate() BigDecimal*
        +getPriceWithTax() BigDecimal
    }
    MenuItem <|-- Food
    MenuItem <|-- Drink
    MenuItem <|-- Dessert
    MenuItemFactory ..> MenuItem : creates
    Menu o-- "*" MenuItem

    class Order {
        -String id
        -LocalDateTime createdAt
        +addItem(MenuItem, int)
        +removeItem(String)
        +pay(PaymentMethod, LocalDate) Payment
        +cancel()
        +getTotal() BigDecimal
        +getStatus() OrderStatus
    }
    Order --> "1" Customer
    Order *-- "*" OrderLine
    OrderLine --> "1" MenuItem
    Order --> "1" OrderState
    Order --> "0..1" Payment

    class OrderState {
        <<interface>>
    }
    OrderState <|.. OpenState
    OrderState <|.. PaidState
    OrderState <|.. CancelledState

    class PaymentMethod {
        <<interface>>
        +pay(BigDecimal, LocalDate) Payment
        +getName() String
    }
    PaymentMethod <|.. AbstractPaymentMethod
    AbstractPaymentMethod <|-- CashPayment
    AbstractPaymentMethod <|-- CreditCardPayment
    AbstractPaymentMethod <|-- MealCardPayment
    AbstractPaymentMethod ..> Payment : creates

    class OrderRepository {
        <<interface>>
    }
    OrderRepository <|.. InMemoryOrderRepository
    class OrderIdGenerator {
        <<interface>>
    }
    OrderIdGenerator <|.. SequentialOrderIdGenerator

    RestaurantService --> Menu
    RestaurantService --> OrderRepository
    RestaurantService --> OrderIdGenerator
    RestaurantService ..> Order
    RestaurantService ..> PaymentMethod
```
