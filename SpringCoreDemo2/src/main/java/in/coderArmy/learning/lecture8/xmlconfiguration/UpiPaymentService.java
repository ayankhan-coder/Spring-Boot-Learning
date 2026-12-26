package in.coderArmy.learning.lecture8.xmlconfiguration;

public class UpiPaymentService implements PaymentService {

    public UpiPaymentService() {
        System.out.println("Upi Service Bean Created");
    }

    @Override
    public void pay() {
        System.out.println("Upi Payment Done");
    }
}
