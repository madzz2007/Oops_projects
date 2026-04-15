import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner S = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = S.nextInt();
        S.nextLine();

        Student[] students = new Student[n];

        
        for (int i = 0; i < n; i++) {
            System.out.println("Enter student details " + (i + 1) + ":");

            System.out.print("Enter Name: ");
            String name = S.nextLine();

            System.out.print("Enter Age: ");
            int age = S.nextInt();
            S.nextLine();

            System.out.print("Enter Department: ");
            String department = S.nextLine();

            students[i] = new Student(name, age, department);
        }


        System.out.println("\nStudent Information:");
        for (int i = 0; i < n; i++) {
            students[i].displayDetails();
        }
    }
}