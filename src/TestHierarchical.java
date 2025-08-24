class Bank {
    void interestRate() {
        System.out.println("General bank interest rate: 5%");
    }
}
class SBI extends Bank {
    void interestRate() {
        System.out.println("SBI interest rate: 6.5%");
    }
}
class HDFC extends Bank {
    void interestRate() {
        System.out.println("HDFC interest rate: 7%");
    }
}
class ICICI extends Bank {
    void interestRate() {
        System.out.println("ICICI interest rate: 6.8%");
    }
}
public class TestHierarchical {
    public static void main(String[] args) {
        SBI sbi = new SBI();
        sbi.interestRate();

        HDFC hdfc = new HDFC();
        hdfc.interestRate();

        ICICI icici = new ICICI();
        icici.interestRate();
    }
}

