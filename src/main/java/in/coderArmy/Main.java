package in.coderArmy;

import in.coderArmy.notification.EmailService;
import in.coderArmy.notification.NotificationService;
import in.coderArmy.notification.PopUpNotificationService;
import in.coderArmy.notification.SmsNotification;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        NotificationService sms = new SmsNotification();
        NotificationService email = new EmailService();
        NotificationService popUp = new PopUpNotificationService();


        OrderService orderService = new OrderService(email);
        orderService.placeOrder();

        OrderService orderService1 = new OrderService(sms);
        orderService1.placeOrder();






    }
}