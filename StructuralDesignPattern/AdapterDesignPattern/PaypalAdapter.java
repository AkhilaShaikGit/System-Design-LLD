package AdapterDesignPattern;

public class PaypalAdapter implements PaymentService {
    PayPalGateway payPalGateway;

    public PaypalAdapter(PayPalGateway payPalGateway){
        this.payPalGateway = payPalGateway;
    }
    @Override
    public void pay(double amount, int cid) {
        String s = payPalGateway.doTransaction(amount, cid);
        if(s.equals("Success")){
            System.out.println("Payment is successful");
        }else{
            System.out.println("Not a valid amount");
        }
    }
}
