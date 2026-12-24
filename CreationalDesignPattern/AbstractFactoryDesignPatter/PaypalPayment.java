package AbstractFactoryDesignPatter;

public class PaypalPayment implements Payment{
    @Override
    public void pay() {
        System.out.println("Payment done using Paypal");
    }


}
