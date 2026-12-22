package in.coderArmy.Practice.beanlifecycle;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan
public class AppConfig {

//    @Bean(initMethod = "start" , destroyMethod = "Stop" )
//    public CartService cartService(){
//        return new CartService();
//    }


}
