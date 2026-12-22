package in.coderArmy.Practice.beanlifecycle;

import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {

        ConfigurableApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);


        CartService cartService = context.getBean(CartService.class);

        cartService.addToCart();
        context.close();


        /*1. Spring container starts
2. Spring reads configuration and annotations
3. Spring creates BeanDefinition
4. Spring instantiates the bean object
5. Spring injects dependencies
6. Spring calls Aware interfaces
7. Spring runs initialization callbacks- @PostConstruct- InitializingBean- custom initMethod
8. Bean is ready to use
9. Application uses the bean
10. Spring runs destruction callbacks- @PreDestroy- DisposableBean- custom destroyMethod
11. Bean is removed*/

    }
}
