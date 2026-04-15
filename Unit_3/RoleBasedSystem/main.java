package RoleBasedSystem;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);

        System.out.print("Select Employee Type (1-Trainer, 2-Manager): ");
        int choice = s.nextInt();
        s.nextLine();

        System.out.print("Enter Name: ");
        String name = s.nextLine();

        System.out.print("Enter ID: ");
        int id = s.nextInt();
        s.nextLine();

        Employee emp;

        if (choice == 1) {
            System.out.print("Enter Course Teaching: ");
            String course = s.nextLine();
            emp = new Trainer(name, id, course);
        } else {
            emp = new Manager(name, id);
        }

        emp.displayRole();

        System.out.print("Select Account Type (1-Savings, 2-Salary): ");
        int accType = s.nextInt();

        System.out.print("Enter Balance: ");
        double balance = s.nextDouble();

        Account acc;

        if (accType == 1) {
            acc = new SavingsAccount(balance);
        } else {
            acc = new SalaryAccount(balance);
        }

        acc.calculateInterest();

        s.close();
    }
}