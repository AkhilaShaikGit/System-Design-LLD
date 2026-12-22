package AbstractFactoryDesignPatter;

public class Main {

    public static void main(String[] args) {
       processPayment(new DebitFactory());
       processPayment(new UPIFactory());
       processPayment(new PaypalFactory());
    }

    public static void processPayment(PaymentFactory payment){
       Payment p = payment.paymentMethod();
       p.pay();

       Receipt r =payment.receiptProcess();
       r.receipt();
    }
}
