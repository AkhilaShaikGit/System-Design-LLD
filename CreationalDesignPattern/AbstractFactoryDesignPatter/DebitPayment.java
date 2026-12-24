package AbstractFactoryDesignPatter;

public class DebitPayment implements Payment{
    @Override
    public void pay() {
        System.out.println("Payment done using Debit Card");
    }


}
