package in.coderArmy.Practice.FoodDelivery;

import org.springframework.stereotype.Component;

@Component
public class RestaurantService {
    private DeliveryService deliveryService;
    public RestaurantService(DeliveryService deliveryService){
        this.deliveryService = deliveryService;
    }
    public void prepareOrder(){
        System.out.println("Restaurant is preparing your order!");
        deliveryService.deliverFood();
    }
}
