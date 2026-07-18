abstract class FoodOrder {
    String customerName;
    double foodAmount;
 
    FoodOrder(String customerName, double foodAmount) {
        this.customerName = customerName;
        this.foodAmount = foodAmount;
    }
 
    abstract double calculateBill(); // abstract method - implemented differently by each order type
 
    void displayBill() {
        System.out.println("Customer     : " + customerName);
        System.out.println("Food Amount  : Rs. " + foodAmount);
        System.out.println("Total Bill   : Rs. " + calculateBill());
    }
}
 
class DineInOrder extends FoodOrder {
    static final double SERVICE_CHARGE_RATE = 0.10; // 10% service charge
    static final double TAX_RATE = 0.05;             // 5% tax
 
    DineInOrder(String customerName, double foodAmount) {
        super(customerName, foodAmount);
    }
 
    double calculateBill() {
        double serviceCharge = foodAmount * SERVICE_CHARGE_RATE;
        double tax = foodAmount * TAX_RATE;
        return foodAmount + serviceCharge + tax;
    }
}
 
class TakeAwayOrder extends FoodOrder {
    static final double PACKING_CHARGE = 30.0; // flat packing charge
    static final double TAX_RATE = 0.05;         // 5% tax
 
    TakeAwayOrder(String customerName, double foodAmount) {
        super(customerName, foodAmount);
    }
 
    double calculateBill() {
        double tax = foodAmount * TAX_RATE;
        return foodAmount + PACKING_CHARGE + tax;
    }
}
 
public class FoodOrderDemo {
    public static void main(String[] args) {
        FoodOrder order1 = new DineInOrder("Rohan Mehta", 1000.0);
        FoodOrder order2 = new TakeAwayOrder("Sneha Kulkarni", 600.0);
 
        System.out.println("----- Dine-In Order -----");
        order1.displayBill();
 
        System.out.println("\n----- Takeaway Order -----");
        order2.displayBill();
    }
}
