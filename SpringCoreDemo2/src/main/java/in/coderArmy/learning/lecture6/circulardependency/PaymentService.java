package in.coderArmy.ok;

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
