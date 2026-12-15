package in.coderArmy.learning.lecture6.beanscopes;

import org.springframework.stereotype.Component;

@Component
public class PaymentService {
    public PaymentService() {
        System.out.println("Payment Service Object Created");
    }
    public void pay(){
        System.out.println("Payment Done");
    }
}
