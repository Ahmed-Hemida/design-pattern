package state;

import model.Order;
import model.OrderState;

final public class CompletedState implements OrderState {
    @Override
    public void cancel(Order order) {
        throw new IllegalStateException("A completed order cannot be cancelled");
    }

    @Override
    public String toString() {
        return "COMPLETED";
    }
}
