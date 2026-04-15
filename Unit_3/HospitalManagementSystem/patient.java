package HospitalManagementSystem;

class Patient extends HospitalMember implements PersonOperations {

    private String disease;

    public Patient(String name, int age, String disease) {
        super(name, age);
        this.disease = disease;
    }

    public void getRole() {
        System.out.println("Role: Patient");
    }

    public void displayDetails() {
        System.out.println("--- Patient Details ---");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Disease: " + disease);
    }
}