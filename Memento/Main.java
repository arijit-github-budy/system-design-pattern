// Originator (Cart): Jiska snapshot lena hai.

// Memento (Snapshot): Jo data ko chupa kar rakhta hai.

// Caretaker (History): Jo snapshots ki list sambhalta hai.

package Memento;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

// 1. Memento (Snapshot ka dabba - Immutable)
class CartMemento {
    private final List<String> items;
    private final double totalAmount;

    public CartMemento(List<String> items, double totalAmount) {
        this.items = new ArrayList<>(items);
        this.totalAmount = totalAmount;
    }

    // Only Originator should ideally access this, but keeping it simple
    public List<String> getItems() {
        return items;
    }

    public double getTotalAmount() {
        return totalAmount;
    }
}

// 2. Originator (Asli Cart)
class ShoppingCart {
    private List<String> items = new ArrayList<>();
    private double totalAmount = 0.0;

    public void addItem(String item, double price) {
        items.add(item);
        totalAmount += price;
    }

    // Sanpshot lene ka method
    public CartMemento save() {
        return new CartMemento(items, totalAmount);
    }

    // Snapshot se data wapas lane ka method
    public void restore(CartMemento memento) {  
        this.items = memento.getItems();
        this.totalAmount = memento.getTotalAmount();
    }

    public void showCart() {
        System.out.println("Cart Items: " + items);
        System.out.println("Total Amount: " + totalAmount);
    }
}

// 3. Caretaker (History manager)
class CartHistory {
    private Stack<CartMemento> history = new Stack<>();

    public void push(CartMemento memento) {
        history.push(memento);
    }

    public CartMemento pop() {
        return history.pop();
    }
}

public class Main {
    public static void main(String[] args) {
        ShoppingCart cart = new ShoppingCart();
        CartHistory history = new CartHistory();

        cart.addItem("Book", 12.99);
        cart.addItem("Pen", 1.99);
        history.push(cart.save());

        cart.showCart();

        cart.addItem("Notebook", 5.99);
        history.push(cart.save());

        cart.showCart();

        cart.restore(history.pop());
        cart.showCart();
    }
}
