package AdapterDesignPattern;

public class Main {

    public static void main(String[] args) {
        PaymentClient client = new PaymentClient(new PaypalAdapter(new PayPalGateway()));
        client.makePayment(1000,123);
        client.makePayment(-1,143);
    }
}
