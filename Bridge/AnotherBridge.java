package Bridge;

// Message Abstraction
class Message {
    private String text;
    private String subject;
    private String phoneNumber;
    private String email;
    private String mediaUrl;

    Message(String text) {
        this.text = text;
    }

    public Message setSubject(String subject) {
        this.subject = subject;
        return this;
    }

    public Message setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
        return this;
    }

    public Message setEmail(String email) {
        this.email = email;
        return this;
    }

    public Message setMediaUrl(String mediaUrl) {
        this.mediaUrl = mediaUrl;
        return this;
    }

    public String getText() {
        return text;
    }

    public String getSubject() {
        return subject;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getEmail() {
        return email;
    }

    public String getMediaUrl() {
        return mediaUrl;
    }

}

// Implemetor
interface MessageSender {
    void sendMessage(Message message);
}

// Concret implementation
class SmsSender implements MessageSender {
    @Override
    public void sendMessage(Message message) {
        System.out.println(
                "SMS to " + message.getPhoneNumber() +
                        ": " + message.getText());
    }
}

class EmailSender implements MessageSender {
    @Override
    public void sendMessage(Message message) {
        System.out.println(
            "Email to " + message.getEmail() +
            " | Subject: " + message.getSubject() +
            " | Body: " + message.getText()
        );
    }
}

class WhatsAppSender implements MessageSender {
    @Override
    public void sendMessage(Message message) {
        System.out.println(
            "WhatsApp: " + message.getText() +
            " | Media: " + message.getMediaUrl()
        );
    }
}

// Abstraction
abstract class Notification {
    protected MessageSender messageSender;
    
    Notification(MessageSender messageSender){
        this.messageSender = messageSender;
    }

    abstract void send(Message message);
}

// Refined Abstraction
class OTPNotification extends Notification {
    public OTPNotification(MessageSender messageSender){
        super(messageSender);
    }

    @Override
    void send(Message message){
        messageSender.sendMessage(message);
    }
}

class PromotionNotification extends Notification {
    public PromotionNotification(MessageSender messageSender){
        super(messageSender);
    }

    @Override
    void send(Message message){
        messageSender.sendMessage(message);
    }
}

// client
public class AnotherBridge {
    public static void main(String[] args) {
        Message smsMsg = new Message("Your OTP is 1234").setPhoneNumber("9734167357");
        Notification smsOtp = new OTPNotification(new SmsSender());
        smsOtp.send(smsMsg);

        Message emailMsg = new Message("Big Sale Today!").setEmail("user@gmail.com").setSubject("Sale Alert");
        Notification emailPromo = new PromotionNotification(new EmailSender());
        emailPromo.send(emailMsg);

        Message waMsg = new Message("Check this out!").setMediaUrl("image.jpg");
        Notification waNotif = new PromotionNotification(new WhatsAppSender());
        waNotif.send(waMsg);
    }
}
