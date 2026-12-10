package in.coderArmy;

import in.coderArmy.notification.NotificationService;

public class OrderService {

    NotificationService notificationService;
    public OrderService(NotificationService notificationService) {      // Dependency Injection
        this.notificationService = notificationService;

    }

    public void placeOrder(){
        System.out.println("Order Placed");
        notificationService.sendNotification();
    }

}
