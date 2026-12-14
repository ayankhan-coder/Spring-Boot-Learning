package in.coderArmy.learning.dependencyinjection.circulardependency;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class PaymentService {

//    @Autowired
    private OrderService orderService;

//    public PaymentService(OrderService orderService) {
//        this.orderService = orderService;
//    }
    public void pay(){
        System.out.println("payment done");
//        orderService.getOrderDetails();    // this is the extra work doing causing circularDependency
    }
}
