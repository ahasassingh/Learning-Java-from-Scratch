interface Discountable {
    double applyDiscount(double price);
}
 
interface Taxable {
    double applyTax(double price);
}
 
abstract class Product implements Discountable, Taxable {
    String name;
    double price;
 
    Product(String name, double price) {
        this.name = name;
        this.price = price;
    }
 
    abstract String getCategory();
 
    void showDetails() {
        double discounted = applyDiscount(price);
        double finalPrice = applyTax(discounted);
        System.out.println(name + " (" + getCategory() + ")");
        System.out.println("  Original Price : Rs. " + price);
        System.out.println("  After Discount : Rs. " + discounted);
        System.out.println("  Final Price    : Rs. " + finalPrice);
    }
}
 
class ElectronicProduct extends Product {
    ElectronicProduct(String name, double price) {
        super(name, price);
    }
 
    String getCategory() {
        return "Electronics";
    }
 
    public double applyDiscount(double price) {
        return price - (price * 0.10); // 10% discount
    }
 
    public double applyTax(double price) {
        return price + (price * 0.18); // 18% GST
    }
}
 
class ClothingProduct extends Product {
    ClothingProduct(String name, double price) {
        super(name, price);
    }
 
    String getCategory() {
        return "Clothing";
    }
 
    public double applyDiscount(double price) {
        return price - (price * 0.20); // 20% discount
    }
 
    public double applyTax(double price) {
        return price + (price * 0.05); // 5% GST
    }
}
 
class GroceryProduct extends Product {
    GroceryProduct(String name, double price) {
        super(name, price);
    }
 
    String getCategory() {
        return "Grocery";
    }
 
    public double applyDiscount(double price) {
        return price; // no discount on grocery items
    }
 
    public double applyTax(double price) {
        return price; // grocery items are tax-free
    }
}
 
public class ECommerceProductSystem {
    public static void main(String[] args) {
        Product[] products = {
            new ElectronicProduct("Bluetooth Headphones", 2000.0),
            new ClothingProduct("Denim Jacket", 1500.0),
            new GroceryProduct("Rice Bag (5kg)", 400.0)
        };
 
        for (Product p : products) {
            p.showDetails();
            System.out.println();
        }
    }
}
