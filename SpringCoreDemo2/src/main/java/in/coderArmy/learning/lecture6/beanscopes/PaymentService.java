package in.coderArmy.learning.lecture6.beanscopes;

import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
//@Scope("prototype")

public class PaymentService {
    OrderService orderService;
    public PaymentService(@Lazy OrderService orderService) {
        System.out.println("Payment Service Object Created");
        this.orderService = orderService;
    }
    public void pay(){
        System.out.println("Payment Done");
    }
}
