package FactoryMethodPattern;

public class Main {

    public static void main(String[] args){
    NotificationFactory emailNotification = new EmailFactory();
   Notification email = emailNotification.createNotifcation();
   email.send();

    NotificationFactory smsNotification = new SmsFactory();
    Notification sms  = smsNotification.createNotifcation();
    sms.send();

    }

}
