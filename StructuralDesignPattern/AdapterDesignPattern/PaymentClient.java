package AdapterDesignPattern;

public class PaymentClient {
    PaymentService service;
    public PaymentClient(PaymentService service){
        this.service = service;
    }

    public void makePayment(double amount, int cid){
        service.pay(amount, cid);
    }
}
