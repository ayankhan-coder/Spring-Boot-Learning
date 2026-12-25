package in.coderArmy.learning.lecture8.xmlconfiguration;

public class PaymentService {

    private String type;
    private int amount;

    public PaymentService(String type,int amount) {
        this.amount = amount;
        this.type = type;
    }

    public void pay(){
        System.out.println("Payment Done With "+type+" Amount :"+amount);
    }
}
