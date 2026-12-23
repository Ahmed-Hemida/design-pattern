package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import state.CancelledState;

public class Order {
    private UserInfo userInfo;
    private final List<OrderItem> items = new ArrayList<>();
    private ShippingInfo shippingInfo;
    private Coupon coupon;
    private OrderState state = new CancelledState();

    public void setUserInfo(UserInfo userInfo) {
        state.setUserInfo(this, userInfo);
    }

    public void addItem(OrderItem item) {
        state.addItem(this, item);
    }

    public void setShippingInfo(ShippingInfo shippingInfo) {
        state.setShippingInfo(this, shippingInfo);
    }

    public void applyCoupon(Coupon coupon) {
        state.applyCoupon(this, coupon);
    }

    public void skipCoupon() {
        state.skipCoupon(this);
    }

    public void submit() {
        state.submit(this);
    }

    public void cancel() {
        state.cancel(this);
    }

    public void changeState(OrderState state) {
        if (state == null) {
            throw new IllegalArgumentException("State cannot be null");
        }
        this.state = state;
        System.out.println("state : "+ this.state.getClass() +" \n"+this.toString());
    }

    public UserInfo getUserInfo() {
        return userInfo;
    }

    public List<OrderItem> getItems() {
        return Collections.unmodifiableList(items);
    }

    public ShippingInfo getShippingInfo() {
        return shippingInfo;
    }

    public Coupon getCoupon() {
        return coupon;
    }

    public OrderState getState() {
        return state;
    }

    public double total() {
        return items.stream().mapToDouble(OrderItem::total).sum();
    }

    public void saveUserInfo(UserInfo userInfo) {
        this.userInfo = userInfo;
    }

    public void saveItem(OrderItem item) {
        items.add(item);
    }

    public void saveShippingInfo(ShippingInfo shippingInfo) {
        this.shippingInfo = shippingInfo;
    }

    public void saveCoupon(Coupon coupon) {
        this.coupon = coupon;
    }

    @Override
    public String toString() {
        return "  Order [userInfo=" + userInfo + ",\n items=" + items + ",\n shippingInfo=" + shippingInfo + ",\n coupon="
                + coupon + ",\n state=" + state + "]";
    }
    
}
