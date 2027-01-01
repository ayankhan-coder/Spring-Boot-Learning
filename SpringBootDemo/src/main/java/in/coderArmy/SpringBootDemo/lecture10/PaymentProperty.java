package in.coderArmy.SpringBootDemo.lecture10;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties("payment-property")
public class PaymentProperty {
    private String type;
    private int retry;

    public String getType() {
        return type;
    }

    public int getRetry() {
        return retry;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setRetry(int retry) {
        this.retry = retry;
    }
}

