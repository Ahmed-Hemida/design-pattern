import payment.Payment;

public class CheckoutController {
    Payment payment;
    CheckoutController(Payment payment) {
        this.payment = payment;
    }

    public void checkout() {
        payment.Authentication();
        payment.inquery();
        // pay 
    }

    public void setPayment(Payment payment) {
        this.payment = payment;
    }
    

}
