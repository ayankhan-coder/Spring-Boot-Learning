package in.coderArmy.learning.lecture5.ioccontainer;


import in.coderArmy.CartService;
import in.coderArmy.User;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration     // defines configuration class
@ComponentScan("in.coderArmy") // scans for the classes who are annotated with @component
public class AppConfig {

    @Bean
    public CartService cartService(){
        return new CartService();
    }
    @Bean
    public User user(){
        return new User("ayan",101);
    }

}
