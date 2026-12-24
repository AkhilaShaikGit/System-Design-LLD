package FactoryMethodPattern;



public class EmailFactory implements NotificationFactory{

    public Notification createNotifcation(){
        return new EmailNotification();
    }

}
