public class RestaurantBilling {
    // Static variable shared by all objects - tracks total orders
    static int totalOrders = 0;
    static final double TAX_RATE = 0.05;        // 5% tax on every bill
    static final double PACKING_CHARGE = 20.0;  // Rs. for takeaway packing
    static final double DELIVERY_CHARGE = 40.0; // Rs. base delivery charge
 
    // Overloaded method 1: Dine-in bill (amount + tax only)
    double calculateBill(double billAmount) {
        totalOrders++;
        return billAmount + (billAmount * TAX_RATE);
    }
 
    // Overloaded method 2: Takeaway bill (amount + packing + tax)
    double calculateBill(double billAmount, double packingCharge) {
        totalOrders++;
        return billAmount + packingCharge + (billAmount * TAX_RATE);
    }
 
    // Overloaded method 3: Delivery bill (amount + delivery + distance + tax)
    double calculateBill(double billAmount, double deliveryCharge, int distanceInKm) {
        totalOrders++;
        double distanceCharge = distanceInKm * 5.0; // Rs. 5 per km
        return billAmount + deliveryCharge + distanceCharge + (billAmount * TAX_RATE);
    }
 
    public static void main(String[] args) {
        RestaurantBilling restaurant = new RestaurantBilling();
 
        double dineIn = restaurant.calculateBill(500.0);
        System.out.println("Dine-in Bill: Rs. " + dineIn);
 
        double takeaway = restaurant.calculateBill(700.0, PACKING_CHARGE);
        System.out.println("Takeaway Bill: Rs. " + takeaway);
 
        double delivery = restaurant.calculateBill(1000.0, DELIVERY_CHARGE, 8);
        System.out.println("Delivery Bill: Rs. " + delivery);
 
        System.out.println("Total orders processed: " + RestaurantBilling.totalOrders);
    }
}

