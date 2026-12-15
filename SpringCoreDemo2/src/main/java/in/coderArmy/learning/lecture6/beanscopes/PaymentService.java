package in.coderArmy.learning.lecture6.beanscopes;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
public class PaymentService {
    public PaymentService() {
        System.out.println("Payment Service Object Created");
    }
    public void pay(){
        System.out.println("Payment Done");
    }
}
