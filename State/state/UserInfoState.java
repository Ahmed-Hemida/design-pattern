package state;

import model.Order;
import model.OrderState;
import model.UserInfo;

final public class UserInfoState implements OrderState {
    @Override
    public void setUserInfo(Order order, UserInfo userInfo) {
        order.saveUserInfo(userInfo);
        order.changeState(new ItemsState());
    }

    @Override
    public String toString() {
        return "_USER_INFO";
    }
}
