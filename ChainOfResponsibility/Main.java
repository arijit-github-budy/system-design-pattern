package ChainOfResponsibility;

// 1. Abstract Handler
abstract class PaymentHandler {
    protected PaymentHandler next;

    public void setNext(PaymentHandler next){
        this.next = next;
    }

    public abstract void handle(String request);

    protected void passToNext(String request){
        if(this.next != null){
            this.next.handle(request);
        }
    }
}

// 2. Concrete Handler 1: Validation
class ValidationHandler extends PaymentHandler {
    public void handle(String request){
        if(request.contains("valid_data")){
            System.out.println("Step 1: Validation Passed.");
            passToNext(request);
        } else {
            System.out.println("Step 1: Validation Failed! Stopping.");
        }
    }
}

// 3. Concrete Handler 2: Authentication
class AuthHandler extends PaymentHandler {
    public void handle(String request){
        if(request.contains("user_logged_in")){
            System.out.println("Step 2: User Authenticated.");
            passToNext(request);
        } else{
            System.out.println("Step 2: Auth Failed! Stopping.");
        }
    }
}

// 4. Concrete Handler 3: Fraud Check
class FraudCheckHandler extends PaymentHandler {
    public void handle(String request){
        if(request.contains("suspicious")){
            System.out.println("Step 3: Fraud Check Passed. Payment Processing...");
            passToNext(request);
        } else{
            System.out.println("Step 3: Fraud Detected! Transaction Blocked.");
        }
    }
}

public class Main {
    public static void main(String[] args) {
        // Build the chain
        PaymentHandler validator = new ValidationHandler();
        PaymentHandler authenticator = new AuthHandler();
        PaymentHandler fraudChecker = new FraudCheckHandler();

        // Jodo chain ko: Validator -> Authenticator -> FraudChecker
        validator.setNext(authenticator);
        authenticator.setNext(fraudChecker);

        // Scenario: A valid request
        System.out.println("--- Processing Payment 1 ---");
        validator.handle("valid_data, user_logged_in");

        // Scenario: A fraud request
        System.out.println("\n--- Processing Payment 2 ---");
        validator.handle("valid_data, user_logged_in, suspicious");
    }
}
