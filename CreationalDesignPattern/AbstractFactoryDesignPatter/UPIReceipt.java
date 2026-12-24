package AbstractFactoryDesignPatter;

public class UPIReceipt implements Receipt{
    @Override
    public void receipt() {
        System.out.println("UPI Receipt");
    }
}
