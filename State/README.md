# State pattern: order form

`Order` is the context and contains all collected form data:

- `UserInfo`
- a list of `OrderItem`
- `ShippingInfo`
- an optional `Coupon`

The current `OrderState` controls which operation is allowed. The normal flow is:

`_USER_INFO -> ITEMS -> _COUPON -> COMPLETED`

Shipping information is collected while moving from the items state to the coupon state. A coupon may be applied, or `skipCoupon()` may be called. Invalid operations throw `IllegalStateException`.

## UML class diagram

```mermaid
classDiagram
    class Order {
        -UserInfo userInfo
        -List~OrderItem~ items
        -ShippingInfo shippingInfo
        -Coupon coupon
        -OrderState state
        +setUserInfo(UserInfo)
        +addItem(OrderItem)
        +setShippingInfo(ShippingInfo)
        +applyCoupon(Coupon)
        +skipCoupon()
        +submit()
        +cancel()
        +changeState(OrderState)
    }

    class OrderState {
        <<interface>>
        +setUserInfo(Order, UserInfo)
        +addItem(Order, OrderItem)
        +setShippingInfo(Order, ShippingInfo)
        +applyCoupon(Order, Coupon)
        +skipCoupon(Order)
        +submit(Order)
        +cancel(Order)
    }

    class UserInfoState
    class ItemsState
    class CouponState
    class CompletedState
    class CancelledState

    class UserInfo {
        +String name
        +String email
    }
    class OrderItem {
        +String productName
        +int quantity
        +double unitPrice
    }
    class ShippingInfo {
        +String address
        +String city
        +String postalCode
    }
    class Coupon {
        +String code
    }

    Order --> OrderState : current state
    Order *-- UserInfo
    Order *-- OrderItem
    Order *-- ShippingInfo
    Order o-- Coupon : optional

    OrderState <|.. UserInfoState
    OrderState <|.. ItemsState
    OrderState <|.. CouponState
    OrderState <|.. CompletedState
    OrderState <|.. CancelledState
```

## Sequence diagram

This is the normal flow when the customer applies a coupon. `skipCoupon()` can be used instead of `applyCoupon()`.

```mermaid
sequenceDiagram
    actor Customer
    participant Order
    participant UserInfoState
    participant ItemsState
    participant CouponState
    participant CompletedState

    Customer->>Order: new Order()
    Customer->>Order: changeState(UserInfoState)
    Customer->>Order: setUserInfo(userInfo)
    Order->>UserInfoState: setUserInfo(Order, userInfo)
    UserInfoState->>Order: saveUserInfo(userInfo)
    UserInfoState->>Order: changeState(ItemsState)

    loop Add products
        Customer->>Order: addItem(item)
        Order->>ItemsState: addItem(Order, item)
        ItemsState->>Order: saveItem(item)
    end

    Customer->>Order: setShippingInfo(shippingInfo)
    Order->>ItemsState: setShippingInfo(Order, shippingInfo)
    ItemsState->>Order: saveShippingInfo(shippingInfo)
    ItemsState->>Order: changeState(CouponState)

    Customer->>Order: applyCoupon(coupon)
    Order->>CouponState: applyCoupon(Order, coupon)
    CouponState->>Order: saveCoupon(coupon)
    CouponState->>Order: changeState(CompletedState)
    Order-->>Customer: state = COMPLETED
```

Compile and run with Java 17 or newer:

```text
javac -d out Main.java model/*.java state/*.java
java -cp out Main
```
