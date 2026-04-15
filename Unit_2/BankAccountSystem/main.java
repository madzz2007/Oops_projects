import java.util.Scanner;

public class BankManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Account Number: ");
        int accNo = sc.nextInt();

        sc.nextLine(); // clear buffer

        System.out.print("Enter Account Holder Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Initial Balance: ");
        double bal = sc.nextDouble();

        BankAccount account = new SavingsAccount(accNo, name, bal);

        System.out.print("\nEnter Deposit Amount: ");
        double dep = sc.nextDouble();
        account.deposit(dep);

        System.out.print("Enter Withdraw Amount: ");
        double wit = sc.nextDouble();
        account.withdraw(wit);

        account.displayAccountDetails();
    }
}