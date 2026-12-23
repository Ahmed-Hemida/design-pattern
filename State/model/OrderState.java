package model;

public interface OrderState {
    default void setUserInfo(Order order, UserInfo userInfo) {
        throw invalid("set user information");
    }

    default void addItem(Order order, OrderItem item) {
        throw invalid("add an item");
    }

    default void setShippingInfo(Order order, ShippingInfo shippingInfo) {
        throw invalid("set shipping information");
    }

    default void applyCoupon(Order order, Coupon coupon) {
        throw invalid("apply a coupon");
    }

    default void skipCoupon(Order order) {
        throw invalid("skip the coupon");
    }

    default void submit(Order order) {
        throw invalid("submit the order");
    }

    default void cancel(Order order) {
        order.changeState(new state.CancelledState());
    }

    private IllegalStateException invalid(String operation) {
        return new IllegalStateException("Cannot " + operation + " while order is in " + this);
    }
}
