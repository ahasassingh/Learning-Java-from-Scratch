class Payment{
    void pay(String cardnumber, int cvv){
        System.out.println("Payment done using card number:" + cardnumber);
    }

    void pay(String upi){
        System.out.println("Payment done using upi id:"+ upi );
    }

    void pay(long accountnumber, String ifsc){
        System.out.println("Payment done using account number:" + accountnumber);
    }
}

public class MOL {
    public static void main(String[] args){

        Payment p = new Payment();
        p.pay("1234-5678-9876-5432", 123);
        p.pay("user@upi");
        p.pay(1234567890, "IFSC0001");


    }
}
