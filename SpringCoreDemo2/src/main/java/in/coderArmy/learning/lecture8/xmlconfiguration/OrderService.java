package in.coderArmy.learning.lecture8.xmlconfiguration;

import java.nio.file.Path;

public class OrderService {

    private PaymentService paymentService;
//    public OrderService(PaymentService paymentService) {
//        this.paymentService = paymentService;
//        System.out.println("Order Service Created");
//    }


    public void setPaymentServiceBean(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    public void placeOrder(){
        paymentService.pay();
        System.out.println("Order Placed");
    }
}
