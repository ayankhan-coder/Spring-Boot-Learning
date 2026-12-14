package in.coderArmy.learning.dependencyinjection.circulardependency;

import org.springframework.stereotype.Component;

@Component
public class PaymentService {
    private OrderService orderService;

    public PaymentService(OrderService orderService) {
        this.orderService = orderService;
    }
    public void pay(){
        System.out.println("payment done");
    }
}
