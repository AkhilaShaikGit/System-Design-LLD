package AbstractFactoryDesignPatter;

public class DebitFactory implements PaymentFactory {
    @Override
    public Payment paymentMethod() {
        return new DebitPayment();
    }

    @Override
    public Receipt receiptProcess() {
        return new DebitReceipt();
    }
}
