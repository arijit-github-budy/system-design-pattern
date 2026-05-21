package Mediator;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

interface Mediator {
    void sendEvent(String event, Object data);
    void register(String event, Colleague colleague);
}

abstract class Colleague {
    protected Mediator mediator;

    public Colleague(Mediator mediator) {
        this.mediator = mediator;
    }
}

interface EventHandler {
    void handle(String event, Object data);
}

class EventMediator implements Mediator {
    private Map<String, List<Colleague>> eventMap = new HashMap<>();

    @Override
    public void register(String event, Colleague colleague) {
        eventMap.computeIfAbsent(event, k -> new ArrayList<>()).add(colleague);
    }

    @Override
    public void sendEvent(String event, Object data) {
        System.out.println("Mediator: Dispatching event -> " + event);
        List<Colleague> colleagues = eventMap.get(event);
        if (colleagues != null) {
            for (Colleague c : colleagues) {
                if (c instanceof EventHandler) {
                    ((EventHandler) c).handle(event, data);
                }
            }
        }
    }
}

class OrderService extends Colleague {

    public OrderService(Mediator mediator) {
        super(mediator);
    }

    public void placeOrder(String orderId) {
        System.out.println("OrderService: Order placed -> " + orderId);

        // Notify mediator
        mediator.sendEvent("ORDER_PLACED", orderId);
    }
}

class PaymentService extends Colleague implements EventHandler {

    public PaymentService(Mediator mediator) {
        super(mediator);
        mediator.register("ORDER_PLACED", this);
    }

    @Override
    public void handle(String event, Object data) {
        System.out.println("PaymentService: Processing payment for " + data);

        // Trigger next event
        mediator.sendEvent("PAYMENT_SUCCESS", data);
    }
}

class InventoryService extends Colleague implements EventHandler {

    public InventoryService(Mediator mediator) {
        super(mediator);
        mediator.register("PAYMENT_SUCCESS", this);
    }

    @Override
    public void handle(String event, Object data) {
        System.out.println("InventoryService: Updating inventory for " + data);
    }
}

class NotificationService extends Colleague implements EventHandler {

    public NotificationService(Mediator mediator) {
        super(mediator);
        mediator.register("PAYMENT_SUCCESS", this);
    }

    @Override
    public void handle(String event, Object data) {
        System.out.println("NotificationService: Sending notification for " + data);
    }
}

public class Another {
    public static void main(String[] args) {

        Mediator mediator = new EventMediator();

        // // Register services
        PaymentService payment = new PaymentService(mediator);
        InventoryService inventory = new InventoryService(mediator);
        NotificationService notification = new NotificationService(mediator);

        OrderService orderService = new OrderService(mediator);

        // Place order
        orderService.placeOrder("ORDER123");
    }
}
