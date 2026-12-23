import model.Coupon;
import model.Order;
import model.OrderItem;
import model.ShippingInfo;
import model.UserInfo;
import state.UserInfoState;

public class Statedesignpattern {
    public static void main(String[] args) {    
        Order order = new Order();
        order.changeState(new UserInfoState());
        order.setUserInfo(new UserInfo("Ahmed", "ahmed@example.com"));
        order.addItem(new OrderItem("Keyboard", 1,  50.00 ));
        order.addItem(new OrderItem("Mouse", 2,  20.00 ));
        order.setShippingInfo(new ShippingInfo("10 Main Street", "Cairo", "11511"));
        order.applyCoupon(new Coupon("WELCOME10"));

        System.out.println("State: " + order.getState());
        System.out.println("Customer: " + order.getUserInfo().name());
        System.out.println("Items: " + order.getItems().size());
        System.out.println("Total before discount: " + order.total());
    }
}
