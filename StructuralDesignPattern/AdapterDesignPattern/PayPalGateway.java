package AdapterDesignPattern;

public class PayPalGateway {

    public String doTransaction(double amount, int cid){
        if(amount > 0 && amount <100000 ){
            return "Success";
        }
        return "Fail";
    }
}
