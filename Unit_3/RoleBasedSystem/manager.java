package RoleBasedSystem;

class Manager extends Employee {

    public Manager(String name, int id) {
        super(name, id);
    }

    public void displayRole() {
        System.out.println("--- Manager Details ---");
        System.out.println("Name: " + name);
        System.out.println("ID: " + id);
        System.out.println("Role: Manages Employees");
    }
}