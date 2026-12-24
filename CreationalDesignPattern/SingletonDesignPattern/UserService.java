package SingletonDesignPattern;

public class UserService {

    public void profile(){
        Logger logger = Logger.getInstance();
        logger.log("User profile created Successfully");
    }
}
