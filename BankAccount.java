public class BankAccount {

    private String accountHolderName;
    private int pin;
    private double balance;

   
    public BankAccount(String accountHolderName,
                       int pin,
                       double balance) {

        this.accountHolderName = accountHolderName;
        this.pin = pin;
        this.balance = balance;
    }

   
    public boolean validatePin(int enteredPin) {

        return this.pin == enteredPin;
    }

    
    public String getAccountHolderName() {

        return accountHolderName;
    }


    public double getBalance() {

        return balance;
    }

    
    public void deposit(double amount) {

        balance = balance + amount;
    }

    
    public boolean withdraw(double amount) {

        if (amount <= balance) {

            balance = balance - amount;
            return true;
        }

        return false;
    }
}