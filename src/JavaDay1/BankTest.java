package JavaDay1;



public class BankTest {
    public static void main(String[] args) {
        SavingsAccount sa = new SavingsAccount();
        FixedDeposit fd = new FixedDeposit();

        System.out.println("General interest rate");
        sa.getInterestRate();
        fd.getInterestRate();
    }
}
