package in.coderArmy.SpringBootDemo.lecture2;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;


@SpringBootApplication
public class DemoApplication {
    public static void main(String[] args) {

//        ApplicationContext context =

                SpringApplication.run(DemoApplication.class, args);

//        PaymentGateway paymentGateway = context.getBean(PaymentGateway.class);
//
//
//        System.out.println(paymentGateway.getRetry());
//        System.out.println(paymentGateway.getType());


    }
}
