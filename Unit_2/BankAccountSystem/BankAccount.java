abstract class BankAccount {

    int accountNumber;
    String accountHolder;
    double balance;

   
    BankAccount(int accountNumber, String accountHolder, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    
    abstract void deposit(double amount);
    abstract void withdraw(double amount);

    
    void displayAccountDetails() {
        System.out.println("\n--- Account Details ---");
        System.out.println("Account Number   : " + accountNumber);
        System.out.println("Account Holder   : " + accountHolder);
        System.out.println("Current Balance  : " + balance);
    }
}