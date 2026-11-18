public class InvestmentAccount extends Account implements InterestBearing, Withdrawable {
    private static final double MINIMUM_DEPOSIT = 500.00;

    public InvestmentAccount(String accountNumber, double initialBalance) {
        super(accountNumber, initialBalance);
        if (initialBalance < MINIMUM_DEPOSIT) {
            throw new IllegalArgumentException("Investment Account requires an opening deposit of at least BWP 500.00.");
        }
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be greater than zero.");
        }
        if (amount > balance) {
            throw new IllegalArgumentException("Insufficient funds.");
        }
        balance -= amount;
        recordTransaction("Withdrawal", amount);
    }

    @Override
    public double calculateMonthlyInterest() {
        return balance * 0.05; // 5% monthly interest
    }
}