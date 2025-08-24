class Bank1 {
    void interestRate() {
        System.out.println("General bank interest rate: 5%");
    }
}

class SBI1 extends Bank {
    void interestRate() {
        System.out.println("SBI interest rate: 6.5%");
    }

    void showRates() {
        interestRate();       // calls SBI's method
        super.interestRate(); // calls Bank's method
    }
}

public class TestSuper2 {
    public static void main(String[] args) {
        SBI1 sbi = new SBI1();
        sbi.showRates();
    }
}
