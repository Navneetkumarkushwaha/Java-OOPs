interface Payment {
    void pay(double amount);  // abstract method
}

class CreditCardPayment implements Payment {
    public void pay(double amount) {
        System.out.println("Paid " + amount + " using Credit Card.");
    }
}

class UPIPayment implements Payment {
    public void pay(double amount) {
        System.out.println("Paid " + amount + " using UPI.");
    }
}

public class TestInterface {
    public static void main(String[] args) {
        Payment p;

        p = new CreditCardPayment();
        p.pay(500.0);

        p = new UPIPayment();
        p.pay(250.0);
    }
}
