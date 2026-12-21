package in.coderArmy.learning.lecture7.beanlifecycle.destructioncallbacks;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan
public class AppConfig {
//    @Bean(initMethod = "start",destroyMethod = "stop")
//    public CartService cartService(){
//        return new CartService();
//    }


}