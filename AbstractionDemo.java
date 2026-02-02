abstract class Bank {
    abstract int getInterestRate();

    void deposit() {
        System.out.println("Amount deposited successfully");
    }
}

class SBI extends Bank {
    int getInterestRate() {
        return 7;
    }
}

class HDFC extends Bank {
    int getInterestRate() {
        return 8;
    }
}

public class AbstractionDemo {
    public static void main(String[] args) {
        Bank myBank;

        myBank = new SBI();
        myBank.deposit();
        System.out.println("SBI Interest: " + myBank.getInterestRate() + "%");

        myBank = new HDFC();
        myBank.deposit();
        System.out.println("HDFC Interest: " + myBank.getInterestRate() + "%");
    }
}