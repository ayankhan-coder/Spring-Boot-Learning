package in.coderArmy.learning.lecture7.beanlifecycle.initialzingmethods.initializingbeaninterface;


import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
        CartService cartService = context.getBean(CartService.class);

        cartService.getValue(2);



    }
}
