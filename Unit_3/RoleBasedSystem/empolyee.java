package RoleBasedSystem;

class Employee {
    protected String name;
    protected int id;

    public Employee(String name, int id) {
        this.name = name;
        this.id = id;
    }

    public void displayRole() {
        System.out.println("Employee Details");
    }
}