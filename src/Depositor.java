public class Depositor extends Thread {
    private final BankAccount account;
    private static final double DEPOSIT_AMOUNT = 100_000.00;
    private static final int TRANSACTION_COUNT = 5;

    public Depositor(BankAccount account) {
        super("Depositor");
        this.account = account;
    }

    @Override
    public void run() {
        for (int i = 0; i < TRANSACTION_COUNT; i++) {
            account.deposit(DEPOSIT_AMOUNT);
            try {
                Thread.sleep(400);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }
}
