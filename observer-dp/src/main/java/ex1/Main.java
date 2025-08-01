package ex1;

public class Main {
    public static void main(String[] args) {

        PaymentManager paymentManager = new PaymentManager();

        PaymentListener p1 = new NotificationManager();
        paymentManager.registerPaymentListener(p1);

        paymentManager.registerPaymentListener(new PaymentEventLogger());

        paymentManager.registerPaymentListener(() -> System.out.println("another listener"));

        paymentManager.pay();
        System.out.println();
        paymentManager.unregisterPaymentListener(p1);
        paymentManager.pay();
    }
}
