package AbstractFactoryDesignPatter;

public class UPIFactory implements PaymentFactory {
    @Override
    public Payment paymentMethod() {
        return new UPIPayment();
    }

    @Override
    public Receipt receiptProcess() {
        return new UPIReceipt();
    }
}
