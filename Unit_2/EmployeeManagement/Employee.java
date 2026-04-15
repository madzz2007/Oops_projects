abstract class Employee {

    int empId;
    String empName;
    double basicSalary;
    double totalSalary;

    
    Employee(int empId, String empName, double basicSalary) {
        this.empId = empId;
        this.empName = empName;
        this.basicSalary = basicSalary;
    }

    
    abstract void calculateSalary();

    
    void displayDetails() {
        System.out.println("\n--- Employee Details ---");
        System.out.println("Employee ID      : " + empId);
        System.out.println("Employee Name    : " + empName);
        System.out.println("Basic Salary     : " + basicSalary);
        System.out.println("Total Salary     : " + totalSalary);
    }
}