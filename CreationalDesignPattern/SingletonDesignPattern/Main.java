package SingletonDesignPattern;

public class Main {

    public static void main(String[] args){

        UserService user = new UserService();
        user.profile();

        OrderService order = new OrderService();
        order.order();

        PaymentService pay = new PaymentService();
        pay.payment();
    }
}
