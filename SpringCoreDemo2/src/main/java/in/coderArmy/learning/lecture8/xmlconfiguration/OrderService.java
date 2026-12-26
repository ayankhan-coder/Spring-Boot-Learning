package in.coderArmy.learning.lecture8.xmlconfiguration;

public class OrderService {

    private PaymentService paymentService;
    public OrderService(PaymentService paymentService) {
        this.paymentService = paymentService;
        System.out.println("Order Service Created");
    }


//    public void setPaymentServiceBean(UpiPaymentService paymentService) {
//        this.paymentService = paymentService;
//    }

    public void placeOrder(){
        paymentService.pay();
        System.out.println("Order Placed");
    }
}
