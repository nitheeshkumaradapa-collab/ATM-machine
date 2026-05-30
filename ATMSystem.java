import java.util.Scanner;

public class ATMSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        BankAccount userAccount =
                new BankAccount("Nitheesh Kumar", 1234, 25000);

        System.out.println("======================================");
        System.out.println("      STATE BANK ATM SYSTEM");
        System.out.println("======================================");

        System.out.print("Enter Your 4-Digit PIN: ");
        int enteredPin = sc.nextInt();

        if (userAccount.validatePin(enteredPin)) {

            int choice;

            do {

                System.out.println("\n=========== ATM MENU ===========");
                System.out.println("1. Account Details");
                System.out.println("2. Check Balance");
                System.out.println("3. Deposit Money");
                System.out.println("4. Withdraw Money");
                System.out.println("5. Exit");
                System.out.println("================================");

                System.out.print("Select an Option: ");
                choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        TransactionService.showAccountDetails(userAccount);
                        break;

                    case 2:
                        TransactionService.checkBalance(userAccount);
                        break;

                    case 3:
                        TransactionService.depositMoney(userAccount, sc);
                        break;

                    case 4:
                        TransactionService.withdrawMoney(userAccount, sc);
                        break;

                    case 5:
                        System.out.println("\nThank You for Banking With Us!");
                        break;

                    default:
                        System.out.println("\nInvalid Option! Try Again.");
                }

            } while (choice != 5);

        } else {

            System.out.println("\nIncorrect PIN!");
            System.out.println("Transaction Blocked.");
        }

        sc.close();
    }
}