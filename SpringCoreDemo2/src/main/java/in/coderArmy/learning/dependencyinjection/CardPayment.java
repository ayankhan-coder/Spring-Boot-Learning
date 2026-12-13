package in.coderArmy.learning.dependencyinjection;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
//@Primary
//@Qualifier
@Qualifier("cp")
public class CardPayment implements PaymentService {
    @Override
    public void pay() {
        System.out.println("Payment By CARD");
    }
}
