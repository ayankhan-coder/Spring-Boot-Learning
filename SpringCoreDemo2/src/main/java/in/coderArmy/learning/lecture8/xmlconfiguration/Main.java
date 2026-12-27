package in.coderArmy.learning.lecture8.xmlconfiguration;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.core.annotation.Order;

public class Main {
    public static void main(String[] args) {

        ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");

        // Get Bean By Type
//        OrderService orderService = context.getBean(OrderService.class); // Error Occurs if 2 Beans are Defined in beans.xml
//        orderService.placeOrder();

        // Get Bean By ID / Name
//        OrderService orderService = (OrderService) context.getBean("orderService"); // good but it is complex line
//        orderService.placeOrder();

        // Get Bean By Both
//        OrderService or = context.getBean("orderService2",OrderService.class); // this is a good approach


//        OrderService orderService = context.getBean("orderService",OrderService.class);
//        orderService.placeOrder();


//        OrderService orderService = context.getBean("orderService",OrderService.class);
//        orderService.placeOrder();


//        UserService userService = context.getBean("userService",UserService.class);
//        System.out.println(userService.getUsers());


        UserService userService = context.getBean("userService",UserService.class);
        context.close();


    }
}
