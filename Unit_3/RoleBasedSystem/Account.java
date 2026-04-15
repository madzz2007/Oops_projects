package RoleBasedSystem;

class Account {
    protected double balance;

    public Account(double balance) {
        this.balance = balance;
    }

    public void calculateInterest() {
        System.out.println("Interest calculation");
    }
}