package Mediator;

// The mediator interface
interface IMediator {
    void notify(Object sender, String event);
}

// The component
abstract class BaseComponent {
    protected IMediator mediator;

    public BaseComponent(IMediator m) {
        this.mediator = m;
    }
}

class OrderService extends BaseComponent {
    public OrderService(IMediator m) {
        super(m);
    }

    public void placeOrder(String orderDetails) {
        System.out.println("OrderService: Order placed successfully.");
        mediator.notify(this, "ORDER_PLACED");
    }
}

class InventoryService extends BaseComponent {
    public InventoryService(IMediator m) {
        super(m);
    }

    public void updateInventory(String orderDetails) {
        System.out.println("InventoryService: Inventory updated for the order.");
    }
}

class NotificationService extends BaseComponent {
    public NotificationService(IMediator m) {
        super(m);
    }

    public void sendNotification() {
        System.out.println("Notification: SMS sent to user.");
    }
}

// Concrete Mediator
class EcommerceMediator implements IMediator {
    private OrderService orderService;
    private InventoryService inventoryService;
    private NotificationService notificationService;

    // Mediator knows about all components
    public void setInventoryService(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    public void setNotificationService(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @Override
    public void notify(Object sender, String event) {
        if (event.equals("ORDER_PLACED")) {
            System.out.println("Mediator: Reacting to ORDER_PLACED event...");
            inventoryService.updateInventory("Order details");
            notificationService.sendNotification();
        }
    }
}

public class Main {
    public static void main(String[] args) {
        EcommerceMediator mediator = new EcommerceMediator();

        OrderService orderService = new OrderService(mediator);
        InventoryService inventoryService = new InventoryService(mediator);
        NotificationService notificationService = new NotificationService(mediator);

        mediator.setInventoryService(inventoryService);
        mediator.setNotificationService(notificationService);

        // OrderService places an order, which triggers the mediator to coordinate the other services
        orderService.placeOrder("Order details");
    }
}
