package Bridge;

interface MessageSender {
    void sendMessage(String text);
}

class SmsSender implements MessageSender {
    @Override
    public void sendMessage(String text) {
        System.out.println("Sending SMS: " + text);
    }
}

class EmailSender implements MessageSender {
    @Override
    public void sendMessage(String text) {
        System.out.println("Sending EMAIL: " + text);
    }
}

class WhatsAppSender implements MessageSender {
    @Override
    public void sendMessage(String text) {
        System.out.println("Sending on WhatsApp: " + text);
    }
}

abstract class Notification {
    protected MessageSender messageSender;

    Notification(MessageSender messageSender) {
        this.messageSender = messageSender;
    }

    abstract void send();
}

class OTP extends Notification {
    public OTP(MessageSender messageSender) {
        super(messageSender);
        this.messageSender = messageSender;
    }

    @Override
    void send() {
        messageSender.sendMessage("Your OTP is 1234");
    }
}

public class Bridge {
    public static void main(String[] args) {
        Notification n1 = new OTP(new SmsSender());
        n1.send();

        Notification n2 = new OTP(new EmailSender());
        n2.send();

        Notification n3 = new OTP(new WhatsAppSender());
        n3.send();
    }
}
