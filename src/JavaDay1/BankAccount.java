package JavaDay1;

public class BankAccount {
	void getInterestRate() {
        System.out.println("General interest rate");
    }
}

class SavingsAccount extends BankAccount {
    void getInterestRate() {
        System.out.println("Savings: 4%");
    }
}

class FixedDeposit extends BankAccount {
    void getInterestRate() {
        System.out.println("FD: 7%");
    }
}

