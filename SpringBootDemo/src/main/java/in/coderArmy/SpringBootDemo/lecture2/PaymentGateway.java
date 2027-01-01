package in.coderArmy.SpringBootDemo.lecture2;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class PaymentGateway {

//    @Value("${paymentGateway.type}")
//    private String type;
//
//    @Value("${paymentGateway.retry}") // we can also do with field
//    private int retry;
//
//    public PaymentGateway(@Value("${paymentGateway.type:Cash}") String type,@Value("${paymentGateway.retry}") int retry) {
//        this.type = type;
//        this.retry = retry;
//    }

    private PaymentProperty paymentProperty;

    public PaymentGateway(PaymentProperty paymentProperty) {
        this.paymentProperty = paymentProperty;
    }

    public String getType(){
        return paymentProperty.getType();
    }
    public int getRetry(){
        return paymentProperty.getRetry();
    }

    public void run(){
        System.out.println(getRetry());
        System.out.println(getType());
    }
}
