package BuilderDesignPattern;

public class UserMigrationService {

    void migrationAlert(){
        Users user = new Users.UserBuilder()
                .setName("AaqilahShaik")
                .setEmail("akhila-shaik@gmail.com")
                .setAge(42)
                .build();

        System.out.println("Migration alert sent to the user: " + user);
    }
}
