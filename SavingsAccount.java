public class SavingsAccount extends Account implements InterestBearing {

    public SavingsAccount(String accountNumber, double initialBalance) {
        super(accountNumber, initialBalance);
    }

    @Override
    public double calculateMonthlyInterest() {
        return balance * 0.0005; // 0.05% monthly interest
    }
}