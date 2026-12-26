package in.coderArmy.learning.lecture8.xmlconfiguration;

public class CardPaymentService implements PaymentService{

    public CardPaymentService() {
        System.out.println("Card Service Bean Created");
    }

    @Override
    public void pay() {
        System.out.println("Card Payment Done");
    }
}
