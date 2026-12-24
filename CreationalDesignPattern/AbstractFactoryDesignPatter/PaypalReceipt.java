package AbstractFactoryDesignPatter;

public class PaypalReceipt implements Receipt{
    @Override
    public void receipt() {
        System.out.println("Paypal Receipt");
    }
}
