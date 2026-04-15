package RoleBasedSystem;

class SalaryAccount extends Account {

    public SalaryAccount(double balance) {
        super(balance);
    }

    public void calculateInterest() {
        System.out.println("Salary Account: No Interest");
    }
}