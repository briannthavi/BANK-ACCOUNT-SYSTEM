public class BankAccount {
    private static final double MAX_WITHDRAWAL = 500_000.00;

    private double balance;

    public BankAccount(double openingBalance) {
        if (Double.isNaN(openingBalance) || Double.isInfinite(openingBalance)
                || openingBalance < 0) {
            throw new IllegalArgumentException("Opening balance must be a non-negative amount.");
        }
        balance = openingBalance;
    }

    public synchronized void deposit(double amount) {
        requirePositiveAmount(amount);
        balance += amount;
        System.out.printf("Deposited MWK %,.2f; balance: MWK %,.2f%n", amount, balance);
        notifyAll();
    }

    public synchronized void withdraw(double amount)
            throws InsufficientFundsException, InterruptedException {
        requirePositiveAmount(amount);
        if (amount > MAX_WITHDRAWAL) {
            throw new InsufficientFundsException(
                    "Withdrawal exceeds the MWK 500,000.00 transaction limit.");
        }

        while (balance < amount) {
            System.out.printf("Waiting to withdraw MWK %,.2f; current balance: MWK %,.2f%n",
                    amount, balance);
            wait();
        }

        balance -= amount;
        System.out.printf("Withdrew MWK %,.2f; balance: MWK %,.2f%n", amount, balance);
    }

    public synchronized double getBalance() {
        return balance;
    }

    private static void requirePositiveAmount(double amount) {
        if (Double.isNaN(amount) || Double.isInfinite(amount) || amount <= 0) {
            throw new IllegalArgumentException("Transaction amount must be a positive number.");
        }
    }
}
