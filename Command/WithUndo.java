package Command;

import java.util.Stack;

// Command Interface with Undo
interface Command {
    void execute();
    void undo();
}

// Receiver 1: Payment System
class PaymentSystem {
    public void deduct(double amount) { System.out.println("Payment: $" + amount + " deducted."); }
    public void refund(double amount) { System.out.println("Payment: $" + amount + " refunded to user."); }
}

// Receiver 2: Inventory System
class InventorySystem {
    public void reduceStock(String item) { System.out.println("Inventory: " + item + " stock decreased by 1."); }
    public void increaseStock(String item) { System.out.println("Inventory: " + item + " stock restored."); }
}

// Concrete Command: Payment
class PaymentCommand implements Command {
    private PaymentSystem ps;
    private double amount;

    public PaymentCommand(PaymentSystem ps, double amount){
        this.ps = ps;
        this.amount = amount;
    }

    @Override
    public void execute() {
        ps.deduct(amount);
    }

    @Override
    public void undo() {
        ps.refund(amount);
    }
}

// Concrete Command: Inventory
class InventoryCommand implements Command {
    private InventorySystem is;
    private String item;

    public InventoryCommand(InventorySystem is, String item) { this.is = is; this.item = item; }

    @Override
    public void execute() { is.reduceStock(item); }

    @Override
    public void undo() { is.increaseStock(item); }
}

class TransactionManager {
    private Stack<Command> history = new Stack<>();

    public void executeCommand(Command cmd){
        try {
            cmd.execute();
            history.push(cmd);
        } catch (Exception e) {
            System.out.println("!!! ERROR detected. Starting Rollback !!!");
            rollback();
        }
    }

    public void rollback(){
        while (!history.isEmpty()) {
            Command lastDone =  history.pop();
            lastDone.undo(); // Piche se undo karna suru karo
        }
    }
}

public class WithUndo {
    public static void main(String[] args) {
        TransactionManager tm = new TransactionManager();
        PaymentSystem ps = new PaymentSystem();
        InventorySystem is = new InventorySystem();

        // 1. Payment Execute
        tm.executeCommand(new PaymentCommand(ps, 1000.00));
        
        // 2. Inventory Execute
        tm.executeCommand(new InventoryCommand(is, "Samsung 26 ultra"));

        // 3. Simulating a Crash at Shipping (Third step)
        System.out.println("\n--- CRASH: Shipping Service is Down! ---");
        tm.executeCommand(new Command() {
            @Override
            public void execute() { throw new RuntimeException("Network Error"); }
            @Override
            public void undo() {}
        });
    }
}
