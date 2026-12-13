package in.coderArmy.Practice.FoodDelivery;

import org.springframework.stereotype.Component;

@Component
public class DeliveryService {

    public void deliverFood(){
        System.out.println("Food is being delivered!");
    }
}