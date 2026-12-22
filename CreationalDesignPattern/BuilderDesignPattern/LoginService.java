package BuilderDesignPattern;

public class LoginService {

    void registerUser(){
        Users u = new Users(new Users.UserBuilder()
                .setName("Akhila Shaik")
                .setEmail("shaikakhila100@gmail.com")
                .setAge(24));

        System.out.println("Successfully registered user: " + u);
    }


}
