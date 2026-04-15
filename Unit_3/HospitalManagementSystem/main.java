package HospitalManagementSystem;

import java.util.Scanner;

public class HospitalManagementSystem {

    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);

        System.out.println("1. Doctor");
        System.out.println("2. Patient");
        System.out.print("Enter Choice: ");
        int choice = s.nextInt();
        s.nextLine();

        System.out.print("Enter Name: ");
        String name = s.nextLine();

        System.out.print("Enter Age: ");
        int age = s.nextInt();
        s.nextLine();

        PersonOperations p;

        if (choice == 1) {
            System.out.print("Enter Specialization: ");
            String spec = s.nextLine();
            p = new Doctor(name, age, spec);
        } else {
            System.out.print("Enter Disease: ");
            String dis = s.nextLine();
            p = new Patient(name, age, dis);
        }

        HospitalMember.displayHospitalName();
        p.getRole();
        p.displayDetails();

        s.close();
    }
}