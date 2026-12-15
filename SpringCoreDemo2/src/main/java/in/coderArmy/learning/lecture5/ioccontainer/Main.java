package in.coderArmy.learning.lecture5.ioccontainer;


import in.coderArmy.CartService;
import in.coderArmy.User;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {

        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
        OrderService orderService = context.getBean(OrderService.class);

        orderService.order();

//        CartService cartService = new CartService();
//        cartService.addToCart();

        CartService cartService = context.getBean(CartService.class);
        cartService.addToCart();

        User user = context.getBean(User.class);
        System.out.println(user.getName());


    }
}