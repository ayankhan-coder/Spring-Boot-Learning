package in.coderArmy.learning.lecture7.beanlifecycle.initialzingmethods.initmethod;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;


@Configuration
//@ComponentScan
public class AppConfig {
    @Bean(initMethod = "start")
    public CartService setCartService(){
        return new CartService();
    }

}
