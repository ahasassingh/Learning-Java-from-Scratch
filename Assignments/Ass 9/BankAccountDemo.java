final class BankAccount { // final class - cannot be inherited
    final String accountNumber; // final variable - cannot be reassigned
    String accountHolder;
    double balance;
 
    BankAccount(String accountNumber, String accountHolder, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
    }
 
    final void displayAccount() { // final method - cannot be overridden
        System.out.println("Account Number : " + accountNumber);
        System.out.println("Account Holder : " + accountHolder);
        System.out.println("Balance        : Rs. " + balance);
    }
 
    void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited Rs. " + amount + " successfully.");
    }
}
 
public class BankAccountDemo {
    public static void main(String[] args) {
        BankAccount account = new BankAccount("ACC1001234", "Ahasas Singh", 25000.0);
        account.displayAccount();
 
        account.deposit(5000.0);
        System.out.println("Updated Balance: Rs. " + account.balance);
 
        // account.accountNumber = "ACC9999999"; // Not allowed - compile-time error
        // class SavingsAccount extends BankAccount {} // Not allowed - compile-time error
    }
}
