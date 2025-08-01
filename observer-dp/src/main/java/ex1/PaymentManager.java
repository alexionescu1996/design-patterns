package ex1;

import java.util.ArrayList;
import java.util.List;

public class PaymentManager {

    private final List<PaymentListener> paymentListeners
            = new ArrayList<>();

    public void pay() {
        paymentListeners.forEach(PaymentListener::paymentMade);
    }

    public void registerPaymentListener(PaymentListener p) {
        paymentListeners.add(p);
    }

    public void unregisterPaymentListener(PaymentListener p) {
        paymentListeners.remove(p);
    }


    //    private final ex1.NotificationManager notificationManager = new ex1.NotificationManager();
//    private final ex1.PaymentEventLogger paymentEventLogger = new ex1.PaymentEventLogger();

//    public void pay() { // notify some payment listener
//        notificationManager.sendNotification();
//        paymentEventLogger.logEvent();
//    }

}
