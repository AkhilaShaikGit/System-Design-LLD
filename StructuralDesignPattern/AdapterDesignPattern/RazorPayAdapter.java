package AdapterDesignPattern;

public class RazorPayAdapter implements PaymentService{

    RazorPayGateway razorPayGateway;

    public RazorPayAdapter(RazorPayGateway razorPayGateway){
        this.razorPayGateway = razorPayGateway;
    }


    @Override
    public void pay(double amount, int cid) {
        int i = razorPayGateway.performTransaction(amount, cid);
        if(i==1){
            System.out.println("Payment done successfully");
        }else{
            System.out.println("OOPS ! payment declined, check the amount should be a valid number and should be less than 10000000");
        }
    }
}
