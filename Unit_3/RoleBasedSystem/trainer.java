package RoleBasedSystem;

class Trainer extends Employee {

    private String course;

    public Trainer(String name, int id, String course) {
        super(name, id);
        this.course = course;
    }

    public void displayRole() {
        System.out.println("--- Trainer Details ---");
        System.out.println("Name: " + name);
        System.out.println("ID: " + id);
        System.out.println("Teaches: " + course);
    }
}