package SingletonDesignPattern;

public class OrderService {

    public void order(){
       Logger logger = Logger.getInstance();
       logger.log("Order placed successfully");
    }
}
