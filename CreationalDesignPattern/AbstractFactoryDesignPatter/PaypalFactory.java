package AbstractFactoryDesignPatter;

public class PaypalFactory implements PaymentFactory{
    @Override
    public Payment paymentMethod() {
        return new PaypalPayment();
    }

    @Override
    public Receipt receiptProcess() {
        return new PaypalReceipt();
    }
}
