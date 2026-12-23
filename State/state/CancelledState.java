package state;
import model.OrderState;
public final class CancelledState implements OrderState {
    @Override
    public String toString() {
        return "CANCELLED";
    }
}
