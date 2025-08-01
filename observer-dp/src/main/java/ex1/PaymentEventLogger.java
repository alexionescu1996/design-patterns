package ex1;

public class PaymentEventLogger
        implements PaymentListener {

    @Override
    public void paymentMade() {
        logEvent();
    }

    private void logEvent() {
        System.out.println("Payment received");
    }
}
