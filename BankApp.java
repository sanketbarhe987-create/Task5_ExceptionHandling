import java.util.Scanner;

public class BankApp {

    public static void main(String[] args) {

        BankAccount account = new BankAccount(5000);
        Scanner sc = new Scanner(System.in);

        try {
            try {
                System.out.print("Enter deposit amount: ");
                double dep = sc.nextDouble();
                account.deposit(dep);
            } catch (InvalidAmountException e) {
                System.out.println("Deposit Error: " + e.getMessage());
            }

            try {
                System.out.print("Enter withdrawal amount: ");
                double wd = sc.nextDouble();
                account.withdraw(wd);
            } catch (InvalidAmountException | InsufficientBalanceException e) {
                System.out.println("Withdrawal Error: " + e.getMessage());
            }

            account.showBalance();

        } catch (Exception e) {
            System.out.println("Unexpected Error: " + e.getMessage());
        }

        sc.close();
    }
}