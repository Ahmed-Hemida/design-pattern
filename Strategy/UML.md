# Payment Strategy UML

The diagram reflects the current implementation of the Strategy pattern. `CheckoutController` receives a `Payment` strategy and delegates checkout operations to it. The strategy can be replaced at runtime with `setPayment()`.

```mermaid
classDiagram
    class StrategyDesignPattern {
        +main(String[] args) void
    }

    class CheckoutController {
        -Payment payment
        +CheckoutController(payment: Payment)
        +checkout() void
        +setPayment(payment: Payment) void
    }

    class Payment {
        <<interface>>
        +Authentication() String
        +inquery() boolean
        +callBack(status: int, message: String) void
    }

    class FawryPayment {
        -successful: boolean
        +Authentication() String
        +inquery() boolean
        +callBack(status: int, message: String) void
    }
    class PayPalPayment {
        -successful: boolean
        +Authentication() String
        +inquery() boolean
        +callBack(status: int, message: String) void
    }
    class PaymobPayment {
        -successful: boolean
        +Authentication() String
        +inquery() boolean
        +callBack(status: int, message: String) void
    }
    class MasterCardPayment {
        +Authentication() String
        +inquery() boolean
        +callBack(status: int, message: String) void
    }

    StrategyDesignPattern ..> CheckoutController : creates and configures
    CheckoutController o--> Payment : holds current strategy
    Payment <|.. FawryPayment
    Payment <|.. PayPalPayment
    Payment <|.. PaymobPayment
    Payment <|.. MasterCardPayment
```
