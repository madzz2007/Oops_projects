package RoleBasedSystem;

class SavingsAccount extends Account {

    public SavingsAccount(double balance) {
        super(balance);
    }

    public void calculateInterest() {
        double interest = balance * 0.05;
        System.out.println("Savings Interest (5%): " + interest);
    }
}