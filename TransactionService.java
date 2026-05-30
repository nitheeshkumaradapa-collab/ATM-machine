import java.util.Scanner;

public class TransactionService {

   
    public static void showAccountDetails(BankAccount account) {

        System.out.println("\n======= ACCOUNT DETAILS =======");
        System.out.println("Account Holder : "
                + account.getAccountHolderName());

        System.out.println("Available Balance : ₹"
                + account.getBalance());

        System.out.println("================================");
    }

    // Check Balance
    public static void checkBalance(BankAccount account) {

        System.out.println("\nCurrent Balance : ₹"
                + account.getBalance());
    }

    // Deposit Money
    public static void depositMoney(BankAccount account,
                                    Scanner sc) {

        System.out.print("\nEnter Deposit Amount : ₹");
        double amount = sc.nextDouble();

        if (amount > 0) {

            account.deposit(amount);

            System.out.println("₹" + amount
                    + " Deposited Successfully.");

            System.out.println("Updated Balance : ₹"
                    + account.getBalance());

        } else {

            System.out.println("Invalid Deposit Amount!");
        }
    }

    
    public static void withdrawMoney(BankAccount account,
                                     Scanner sc) {

        System.out.print("\nEnter Withdrawal Amount : ₹");
        double amount = sc.nextDouble();

        if (amount > 0) {

            boolean status = account.withdraw(amount);

            if (status) {

                System.out.println("Please Collect Your Cash.");

                System.out.println("Remaining Balance : ₹"
                        + account.getBalance());

            } else {

                System.out.println("Insufficient Balance!");
            }

        } else {

            System.out.println("Invalid Withdrawal Amount!");
        }
    }
}