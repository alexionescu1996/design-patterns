package adapter.ex1;

import adapter.ex1.dependency.DependencyNotificationSender;

public class AppNotificationSender
        implements AnotherNotificationSender {

    private final DependencyNotificationSender dependencyNotificationSender;

    public AppNotificationSender(DependencyNotificationSender dependencyNotificationSender) {
        this.dependencyNotificationSender = dependencyNotificationSender;
    }

    @Override
    public void sendNotification() {
        dependencyNotificationSender.send();
    }
}
