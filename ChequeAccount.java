public class ChequeAccount extends Account implements Withdrawable {
    private String employer;
    private String employerAddress;

    public ChequeAccount(String accountNumber, double initialBalance, String employer, String employerAddress) {
        super(accountNumber, initialBalance);
        this.employer = employer;
        this.employerAddress = employerAddress;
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

    public String getEmployer() {
        return employer;
    }

    public String getEmployerAddress() {
        return employerAddress;
    }
}