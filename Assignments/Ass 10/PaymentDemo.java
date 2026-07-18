abstract class Payment {
    double amount;
 
    Payment(double amount) {
        this.amount = amount;
    }
 
    abstract void processPayment(); // abstract method - must be implemented by subclasses
 
    void printReceipt() {
        System.out.println("Amount Paid : Rs. " + amount);
    }
}
 
class CreditCardPayment extends Payment {
    String cardNumber;
 
    CreditCardPayment(double amount, String cardNumber) {
        super(amount);
        this.cardNumber = cardNumber;
    }
 
    void processPayment() {
        System.out.println("Processing Credit Card payment...");
        System.out.println("Card Number : XXXX-XXXX-XXXX-" + cardNumber.substring(cardNumber.length() - 4));
        printReceipt();
    }
}
 
class UPIPayment extends Payment {
    String upiId;
 
    UPIPayment(double amount, String upiId) {
        super(amount);
        this.upiId = upiId;
    }
 
    void processPayment() {
        System.out.println("Processing UPI payment...");
        System.out.println("UPI ID      : " + upiId);
        printReceipt();
    }
}
 
public class PaymentDemo {
    public static void main(String[] args) {
        Payment payment1 = new CreditCardPayment(2500.0, "4521987612345678");
        Payment payment2 = new UPIPayment(750.0, "ahasas@upi");
 
        payment1.processPayment();
        System.out.println();
        payment2.processPayment();
    }
}
