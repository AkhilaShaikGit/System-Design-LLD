package AbstractFactoryDesignPatter;

public interface PaymentFactory {

    public Payment paymentMethod();

    public Receipt receiptProcess();
}
