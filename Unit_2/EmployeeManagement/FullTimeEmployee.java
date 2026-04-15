class FullTimeEmployee extends Employee {

    double hra;
    double bonus;

    
    FullTimeEmployee(int empId, String empName, double basicSalary) {
        super(empId, empName, basicSalary);
    }

    
    void calculateSalary() {

        hra = basicSalary * 0.20;

        if (basicSalary >= 30000) {
            bonus = 5000;
        } else {
            bonus = 3000;
        }

        totalSalary = basicSalary + hra + bonus;
    }
}