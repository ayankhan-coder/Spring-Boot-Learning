package in.coderArmy.learning.lecture6.beanscopes;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {

        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);


        OrderService orderService = context.getBean(OrderService.class);
        OrderService orderService1 = context.getBean(OrderService.class);

        /* singleton is by default and it returns the same object when ever it is called and not matter how many times we call the bean Spring doest not create it
        by itSelf
        but we can always create it manually using new keyword
         */

        /*prototype scope does not create object initially it creates a new object whenever it calls */

        /*@Lazy can also help resolve Circular Dependency but resolving is not good approach and preventing that
         circular dependency does not happen is a good approach */




    }
}
