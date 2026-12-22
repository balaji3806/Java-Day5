package DAY5;


class Notification {
    void sendNotification(String msg) {
        System.out.println("General Notification: " + msg);
    }
}

class EmailNotification extends Notification {
    @Override
    void sendNotification(String msg) {
        System.out.println("Email Notification: " + msg);
    }
}

class SMSNotification extends Notification {
    @Override
    void sendNotification(String msg) {
        System.out.println("SMS Notification: " + msg);
    }
}

class PushNotification extends Notification {
    @Override
    void sendNotification(String msg) {
        System.out.println("Push Notification: " + msg);
    }
}

public class Override4 {
    public static void main(String[] args) {

        Notification n;

        n = new EmailNotification();
        n.sendNotification("Hello");

        n = new SMSNotification();
        n.sendNotification("Hello");

        n = new PushNotification();
        n.sendNotification("Hello");
    }
}
