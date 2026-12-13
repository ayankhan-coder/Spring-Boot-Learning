package in.coderArmy.Practice.FoodDelivery;

import org.springframework.beans.factory.annotation.Autowired;


public class CustomerService {

    private RestaurantService restaurantService;

    @Autowired
    public CustomerService(RestaurantService restaurantService) {
        this.restaurantService = restaurantService;
    }

    public void placeOrder(){
        System.out.println("Customer has placed an order!");
        restaurantService.prepareOrder();

    }


}
