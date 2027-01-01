package in.coderArmy.SpringBootDemo.lecture2;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class PaymentGateway {

    @Value("${paymentGateway.type}")
    private String type;

    @Value("${paymentGateway.retry}") // we can also do with field
    private int retry;

    public PaymentGateway(@Value("${paymentGateway.type:Cash}") String type,@Value("${paymentGateway.retry}") int retry) {
        this.type = type;
        this.retry = retry;
    }

    public String getType() {
        return type;
    }

    public int getRetry() {
        return retry;
    }

    public void setRetry(int retry) {
        this.retry = retry;
    }

    public void setType(String type) {
        this.type = type;
    }
}
