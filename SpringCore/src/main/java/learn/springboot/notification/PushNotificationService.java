package learn.springboot.notification;

public class PushNotificationService implements NotificationService {
  @Override
  public void sendNotification(){
    System.out.println("send push notification");
  }
}
