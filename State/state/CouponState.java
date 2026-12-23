package state;
import model.Coupon;
import model.Order;
import model.OrderState;

final public class CouponState implements OrderState {
    @Override
    public void applyCoupon(Order order, Coupon coupon) {
        order.saveCoupon(coupon);
        order.changeState(new CompletedState());
    }

    @Override
    public void skipCoupon(Order order) {
        order.changeState(new CompletedState());
    }

    @Override
    public void submit(Order order) {
        order.changeState(new CompletedState());
    }

    @Override
    public String toString() {
        return "_COUPON";
    }
}
