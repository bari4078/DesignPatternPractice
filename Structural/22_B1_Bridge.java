

interface MessageChannel{
    public void sendMessage(String content);
}

class EmailChannel implements MessageChannel{
    public void sendMessage(String content){
        System.out.println("Email: "+content);
    }
}

class SMSChannel implements MessageChannel{
    public void sendMessage(String content){
        System.out.println("SMS: "+ content);
    }
}

abstract class Notification{
    protected MessageChannel channel;
    public Notification(MessageChannel channel){
        this.channel = channel;
    }

    public abstract void dispatch();
}

class PaymentFailNotification extends Notification{
    public PaymentFailNotification(MessageChannel channel){
        super(channel);
    }

    public void dispatch(){
        String message = "Payment Failed";
        channel.sendMessage(message);
    }
}

class DispatchNotification extends Notification{
    public DispatchNotification(MessageChannel channel){
        super(channel);
    }

    public void dispatch(){
        String message = "Dispatched";
        channel.sendMessage(message);
    }
}

class Demo{
    public static void main(String[] args) {
        MessageChannel email = new EmailChannel();
        MessageChannel smsChannel = new SMSChannel();

        Notification paymentAlertSMS = new PaymentFailNotification(smsChannel);
        Notification dispatchEmail = new DispatchNotification(email);

        paymentAlertSMS.dispatch();
        dispatchEmail.dispatch();
    }
}