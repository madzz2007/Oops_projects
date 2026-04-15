import java.util.*;

// Base Class (Encapsulation)
class Person {
    private int id;
    private String name;

    public Person(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() { return id; }
    public String getName() { return name; }

    public void display() {
        System.out.println("ID: " + id + " Name: " + name);
    }
}

// Inheritance - Doctor
class Doctor extends Person {
    private String specialization;

    public Doctor(int id, String name, String specialization) {
        super(id, name);
        this.specialization = specialization;
    }

    // Method Overriding
    public void display() {
        System.out.println("Doctor -> ID: " + getId() +
                " Name: " + getName() +
                " Specialization: " + specialization);
    }
}

// Inheritance - Patient
class Patient extends Person {
    private String disease;

    public Patient(int id, String name, String disease) {
        super(id, name);
        this.disease = disease;
    }

    // Method Overriding
    public void display() {
        System.out.println("Patient -> ID: " + getId() +
                " Name: " + getName() +
                " Disease: " + disease);
    }
}

// Composition - Hospital
class Hospital {
    private List<Doctor> doctors = new ArrayList<>();
    private List<Patient> patients = new ArrayList<>();

    public void addDoctor(Doctor d) {
        doctors.add(d);
        System.out.println("Doctor Added");
    }

    public void addPatient(Patient p) {
        patients.add(p);
        System.out.println("Patient Added");
    }

    public void showDoctors() {
        for (Doctor d : doctors) {
            d.display();
        }
    }

    public void showPatients() {
        for (Patient p : patients) {
            p.display();
        }
    }
}

// Main Class
public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Hospital hospital = new Hospital();

        while (true) {
            System.out.println("\n--- Hospital Menu ---");
            System.out.println("1. Add Doctor");
            System.out.println("2. Add Patient");
            System.out.println("3. Show Doctors");
            System.out.println("4. Show Patients");
            System.out.println("5. Exit");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Doctor ID: ");
                    int did = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Doctor Name: ");
                    String dname = sc.nextLine();

                    System.out.print("Enter Specialization: ");
                    String spec = sc.nextLine();

                    hospital.addDoctor(new Doctor(did, dname, spec));
                    break;

                case 2:
                    System.out.print("Enter Patient ID: ");
                    int pid = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Patient Name: ");
                    String pname = sc.nextLine();

                    System.out.print("Enter Disease: ");
                    String dis = sc.nextLine();

                    hospital.addPatient(new Patient(pid, pname, dis));
                    break;

                case 3:
                    hospital.showDoctors();
                    break;

                case 4:
                    hospital.showPatients();
                    break;

                case 5:
                    System.out.println("Thank You!");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}
