package AbstractFactoryDesignPatter;

public class DebitReceipt implements Receipt{
    @Override
    public void receipt() {
        System.out.println("Debit Receipt");
    }
}
