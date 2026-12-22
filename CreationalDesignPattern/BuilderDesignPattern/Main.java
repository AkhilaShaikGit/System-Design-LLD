package BuilderDesignPattern;

public class Main {

    public static void main(String[] args){

        LoginService lService = new LoginService();
        lService.registerUser();
        EmailService eService = new EmailService();
        eService.sendEmailNotification();
        UserMigrationService uService = new UserMigrationService();
        uService.migrationAlert();

    }
}
