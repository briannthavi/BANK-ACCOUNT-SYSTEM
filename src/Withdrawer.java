public class Withdrawer implements Runnable {
    private final BankAccount account;
    private static final double WITHDRAWAL_AMOUNT = 80_000.00;
    private static final int TRANSACTION_COUNT = 5;

    public Withdrawer(BankAccount account) {
        this.account = account;
    }

    @Override
    public void run() {
        for (int i = 0; i < TRANSACTION_COUNT; i++) {
            try {
                account.withdraw(WITHDRAWAL_AMOUNT);
                Thread.sleep(400);
            } catch (InsufficientFundsException e) {
                System.out.println("Withdrawal declined: " + e.getMessage());
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }
}
