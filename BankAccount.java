public class BankAccount {
    
    // Fields
    private String firstName;
    private String lastName;
    private int accountId;
    protected double balance;

    // Constructor
    public BankAccount() {
        balance = 0.0;
    }

    // Deposit method
    public void deposit(double amount) {
        balance += amount;
    }

    // Withdraw method
    public void withdraw(double amount){
        balance -= amount;
    }

    // Setters
    
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setAccountId(int accountId) {
        this.accountId = accountId;
    }

    // Getters
    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public int getAccountId() {
        return accountId;
    }

    public double getBalance() {
        return balance;
    }

    // Account summary
    public void accountSummary() {
        System.out.println("Account Summary:");
        System.out.println("Account ID: " + accountId);
        System.out.println("Account Holder: " + firstName + " " + lastName);
        System.out.println("Current Balance: $" + String.format("%.2f", balance));
    }
}
