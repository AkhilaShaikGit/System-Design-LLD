package AdapterDesignPattern;

public class RazorPayGateway {

    public int performTransaction(double amount, int cid){
        if(amount >0 && amount <= 10000000){
            return 1;
        }
        return -1;
    }
}
