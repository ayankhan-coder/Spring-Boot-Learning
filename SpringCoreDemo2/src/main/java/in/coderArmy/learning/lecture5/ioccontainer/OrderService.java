package in.coderArmy.learning.lecture5.ioccontainer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class OrderService {

//    @Autowired     // Field Injection not recommended
    PaymentService paymentService;


    @Autowired       // Constructor Injection recommended approach
    public OrderService(@Qualifier("cp") PaymentService paymentService) {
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
