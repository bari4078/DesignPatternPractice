interface Notification{
    public void send(String message);
}

class EmailNotification implements Notification{
    public void send(String message){
        System.out.println("This is an email notification");
        System.out.println(message);
    }
}

class SMSNotification implements Notification{
    public void send(String message){
        System.out.println("This is an SMS notification");
        System.out.println(message);
    }
}

class PushNotification implements Notification{
    public void send(String message){
        System.out.println("This is a Push notification");
        System.out.println(message);
    }
}

abstract class NotificationDecorator implements Notification{
    protected Notification wrappedNotification;

    public NotificationDecorator(Notification notif){
        wrappedNotification = notif;
    }

    @Override
    public void send(String message){
        wrappedNotification.send(message);
    }
}

class EncryptionDecorator extends NotificationDecorator{
    public EncryptionDecorator(Notification notif){
        super(notif);
    }

    @Override
    public void send(String message){
        String encryptedMsg = encrypt(message);
        super.send(encryptedMsg);
    }

    private String encrypt(String msg){
        return "{Encrypted}-\""+msg+"\"";  
    }

}

class PriorityDecorator extends NotificationDecorator{
    public PriorityDecorator(Notification notif){
        super(notif);
    }

    @Override
    public void send(String msg){
        super.send("[High Priority]- " + msg);
    }
}

class LoggingDecorator extends NotificationDecorator{
    public LoggingDecorator(Notification notif){
        super(notif);
    }

    @Override
    public void send(String msg){
        super.send(msg);
        log(msg);
    }

    public void log(String msg){
        System.out.println("Logged message: "+msg);
    }
}

class Main{
    public static void main(String[] args) {
        String helloMsg = "Hello";

        Notification sendHello = new SMSNotification();

        sendHello = new LoggingDecorator(sendHello);
        sendHello = new EncryptionDecorator(sendHello);
        sendHello = new PriorityDecorator(sendHello);

        sendHello.send(helloMsg);
    }
}