package BuilderDesignPattern;

public class EmailService {

    public void sendEmailNotification(){
        Users user = new Users.UserBuilder()
                .setName("AaqilahShaik")
                .setEmail("akhilashaik@gmail.com")
                .build();

        System.out.println("Email Successfully sent to the User : "+user);
    }
}
