package Decorator;

// 1. Component Interface
interface MessageService {
    void send(String message);
}

// 2. Concrete Component (Base functionality)
class BasicMessageService implements MessageService {
    @Override
    public void send(String message) {
        System.out.println("Sending: " + message);
    }
}

// 3. Base Decorator (Ye bhi interface implement karta hai aur apne andar ek object rakhta hai)
abstract class MessageDecorator implements MessageService {
    protected MessageService wrappedService;

    public MessageDecorator(MessageService service) {
        this.wrappedService = service;
    }

    public void send(String message) {
        wrappedService.send(message);
    }
}

// 4. Concrete Decorators (Asli Power)

class EncryptionDecorator extends MessageDecorator {
    public EncryptionDecorator(MessageService service) { super(service); }

    @Override
    public void send(String message) {
        String encrypted = "###" + message + "###"; // Dummy encryption
        System.out.println("Log: Message Encrypted.");
        super.send(encrypted);
    }
}

class LoggingDecorator extends MessageDecorator {
    public LoggingDecorator(MessageService service) { super(service); }

    @Override
    public void send(String message) {
        System.out.println("Log: Sending message at " + new java.util.Date());
        super.send(message);
    }
}

public class Main {
    
    public static void main(String[] args) {
        // Scenario 1: Simple Message
        MessageService simple = new BasicMessageService();
        
        // Scenario 2: Message with Logging
        MessageService logged = new LoggingDecorator(simple);
        
        // Scenario 3: Message with Logging AND Encryption (Double Wrapping!)
        MessageService secureAndLogged = new EncryptionDecorator(new LoggingDecorator(new BasicMessageService()));

        System.out.println("--- Test 1 ---");
        simple.send("Hello");

        System.out.println("\n--- Test 2 ---");
        secureAndLogged.send("Top Secret");
    }
}
