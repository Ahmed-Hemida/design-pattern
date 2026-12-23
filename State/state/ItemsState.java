package state;
import model.Order;
import model.OrderItem;
import model.OrderState;
import model.ShippingInfo;

final public class ItemsState implements OrderState {
    @Override
    public void addItem(Order order, OrderItem item) {
        order.saveItem(item);
    }

    @Override
    public void setShippingInfo(Order order, ShippingInfo shippingInfo) {
        if (order.getItems().isEmpty()) {
            throw new IllegalStateException("At least one item is required");
        }
        order.saveShippingInfo(shippingInfo);
        order.changeState(new CouponState());
    }

    @Override
    public String toString() {
        return "ITEMS";
    }
}
