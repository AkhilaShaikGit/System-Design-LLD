package SingletonDesignPattern;

public class PaymentService {

    public void payment(){
        Logger logger = Logger.getInstance();
        logger.log("Payment done successfully");
    }
}
