package in.coderArmy;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class OrderService {

//    @Autowired     // Field Injection not recommended
    PaymentService paymentService;


    @Autowired       // Constructor Injection recommended approach
    public OrderService(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

//    @Autowired    // Setter Injection
//    public void SetPayment(PaymentService paymentService){
//        this.paymentService = paymentService;
//    }

    public void order(){
        paymentService.pay();
        System.out.println("Order Successful");
    }
}
