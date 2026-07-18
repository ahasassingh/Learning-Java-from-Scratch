public class FoodDeliveryApp {
    private String customerName;
    private String restaurantName;
    private double orderAmount;
 
    FoodDeliveryApp(String customerName, String restaurantName, double orderAmount) {
        this.customerName = customerName;
        this.restaurantName = restaurantName;
        this.orderAmount = orderAmount;
    }
 
    // Inner class - handles order details, has access to outer class's private members
    class OrderDetails {
        void display() {
            System.out.println("Customer      : " + customerName);
            System.out.println("Restaurant    : " + restaurantName);
            System.out.println("Order Amount  : Rs. " + orderAmount);
        }
    }
 
    // Interface used to demonstrate anonymous classes for status updates
    interface DeliveryStatus {
        void updateStatus();
    }
 
    public static void main(String[] args) {
        FoodDeliveryApp order = new FoodDeliveryApp("Ahasas Singh", "Spice Villa", 549.0);
 
        // Using the inner class to display order details
        FoodDeliveryApp.OrderDetails details = order.new OrderDetails();
        details.display();
 
        // Anonymous class 1: Order placed status
        DeliveryStatus orderPlaced = new DeliveryStatus() {
            public void updateStatus() {
                System.out.println("\nStatus Update: Order has been placed successfully.");
            }
        };
 
        // Anonymous class 2: Out for delivery status
        DeliveryStatus outForDelivery = new DeliveryStatus() {
            public void updateStatus() {
                System.out.println("Status Update: Order is out for delivery.");
            }
        };
 
        // Anonymous class 3: Delivered status
        DeliveryStatus delivered = new DeliveryStatus() {
            public void updateStatus() {
                System.out.println("Status Update: Order has been delivered. Enjoy your meal!");
            }
        };
 
        orderPlaced.updateStatus();
        outForDelivery.updateStatus();
        delivered.updateStatus();
    }
}

