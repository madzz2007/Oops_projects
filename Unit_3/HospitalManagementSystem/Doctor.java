package HospitalManagementSystem;

class Doctor extends HospitalMember implements PersonOperations {

    private String specialization;

    public Doctor(String name, int age, String specialization) {
        super(name, age);
        this.specialization = specialization;
    }

    public void getRole() {
        System.out.println("Role: Doctor");
    }

    public void displayDetails() {
        System.out.println("--- Doctor Details ---");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Specialization: " + specialization);
    }
}