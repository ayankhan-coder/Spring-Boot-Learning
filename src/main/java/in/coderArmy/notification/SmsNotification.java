package in.coderArmy.notification;

public class SmsNotification implements NotificationService {

    @Override
    public void sendNotification() {
        System.out.println("Sms Notification Sent");
    }
}
