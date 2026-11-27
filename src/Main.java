import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        Scanner scanner = new Scanner(System.in);
        try {
            System.out.print("Enter account holder's name: ");
            String accountHolder = scanner.nextLine().trim();
            if (accountHolder.isEmpty()) {
                System.out.println("The account holder's name cannot be empty.");
                return;
            }

            System.out.print("Enter opening balance in MWK: ");
            double openingBalance = scanner.nextDouble();
            BankAccount account = new BankAccount(openingBalance);
            System.out.println("Welcome, " + accountHolder + ".");
            System.out.printf("Opening balance: MWK %,.2f%n", account.getBalance());

            Depositor depositor = new Depositor(account);
            Thread withdrawer = new Thread(new Withdrawer(account), "Withdrawer");
            depositor.setPriority(Thread.MAX_PRIORITY);
            withdrawer.setPriority(Thread.MIN_PRIORITY);

            depositor.start();
            withdrawer.start();
            depositor.join();
            withdrawer.join();

            System.out.printf("Final balance: MWK %,.2f%n", account.getBalance());
        } catch (InputMismatchException e) {
            System.out.println("Invalid input: enter a valid numeric opening balance.");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid opening balance: " + e.getMessage());
        } finally {
            System.out.println("Thank you for using the bank account system. Goodbye.");
            scanner.close();
        }
    }
}
