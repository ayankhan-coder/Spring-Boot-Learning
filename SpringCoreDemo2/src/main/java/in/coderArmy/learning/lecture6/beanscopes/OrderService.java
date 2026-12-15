package in.coderArmy.learning.lecture6.beanscopes;

import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
//@Scope("singleton") /*Spring creates exactly one object for a bean definition inside the Spring container, stores it, and returns the same object whenever needed.*/
//@Scope("prototype")/*Spring creates a new object every time that bean is requested from the container*/
//@Lazy /*Do not create the bean during startup. Create it only when someone actually asks for it.*/
public class OrderService {

    private PaymentService paymentService;

    public OrderService(PaymentService paymentService) {
        System.out.println("Order Service Object Created");
        this.paymentService = paymentService;
    }

    public void placeOrder(){
        System.out.println("Order Placed");
    }
}
