package in.coderArmy.Practice.FoodDelivery;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan
public class AppConfig {

    @Bean
    public CustomerService customerService(RestaurantService restaurantService){
        return new CustomerService(restaurantService);
    }

}