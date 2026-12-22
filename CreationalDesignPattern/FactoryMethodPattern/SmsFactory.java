package FactoryMethodPattern;

public class SmsFactory implements NotificationFactory{

    public Notification createNotifcation(){
        return new SmsNotification();
    }
}
