package in.coderArmy.learning.lecture5.ioccontainer;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
//@Primary
//@Qualifier
@Qualifier("up")
public class UpiPayment implements PaymentService {
    @Override
    public void pay() {
        System.out.println("Payment By UPI");
    }
}
