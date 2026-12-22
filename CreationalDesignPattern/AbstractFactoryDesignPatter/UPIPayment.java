package AbstractFactoryDesignPatter;

public class UPIPayment  implements Payment{
    @Override
    public void pay() {
        System.out.println("Payment is done using UPI method");
    }


}
