class Employee implements Payroll {

    private int empId;
    private String empName;
    private double basicSalary;
    private double hra;
    private double da;
    private double totalSalary;


    public Employee(int empId, String empName, double basicSalary) {
        this.empId = empId;
        this.empName = empName;
        this.basicSalary = basicSalary;
    }


    public void calculateSalary() {
        hra = basicSalary * 0.20;
        da = basicSalary * 0.10;
        totalSalary = basicSalary + hra + da;
    }

    public void displayPayroll() {
        System.out.println("\n--- Employee Payroll ---");
        System.out.println("Employee ID     : " + empId);
        System.out.println("Employee Name   : " + empName);
        System.out.println("Basic Salary    : " + basicSalary);
        System.out.println("HRA             : " + hra);
        System.out.println("DA              : " + da);
        System.out.println("Total Salary    : " + totalSalary);
    }
}