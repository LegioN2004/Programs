abstract class Payment {
    double amount;

    Payment(double amount){
        this.amount = amount;
    }

    abstract void processPayment();

    void generateReceipt() {
        System.out.println("Receipt generated for: " + amount);
    }

}


class upiPayment extends Payment{
    String upiID;

    upiPayment(double amount, String upiID){
        super(amount);
        this.upiID = upiID;
    }
    
    @Override
    void processPayment() {
        System.out.println("Authenticating UPI pin " + upiID + " and transferring: " + amount);
    }
}

public class PaymentDemo {
    public static void main(String[] args) {
        Payment pay1 = new upiPayment(10000000, "user123456@oksbi");
        pay1.processPayment();
        pay1.generateReceipt();
    }
} 

