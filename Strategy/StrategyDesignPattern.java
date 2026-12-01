import services.FawryPayment;
import services.PayPalPayment;
import services.PaymobPayment;


public class StrategyDesignPattern {

    public static void main(String[] args) {

        CheckoutController checkoutController = null;
        String paymentMethod = "paymob"; // This can be dynamically set based on user input or configuration
        switch (paymentMethod) {
            case "fawry":
                checkoutController = new CheckoutController(new FawryPayment());
                break;
            case "paypal":
                checkoutController = new CheckoutController(new PayPalPayment());
                break;
            case "paymob":
                checkoutController = new CheckoutController(new PaymobPayment());
                break;
            default:
                throw new IllegalArgumentException("Invalid payment method: " + paymentMethod);
        }
        checkoutController.checkout();
        paymentMethod = "fawry";
        switch (paymentMethod) {
             case "fawry":
                checkoutController.setPayment(new FawryPayment());
                break;
            case "paypal":
                checkoutController.setPayment(new PayPalPayment());
                break;
            case "paymob":
                checkoutController.setPayment(new PaymobPayment());
                break;
            default:
                throw new IllegalArgumentException("Invalid payment method: " + paymentMethod);
        }
        checkoutController.checkout();

    }
}
