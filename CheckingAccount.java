public class CheckingAccount extends BankAccount {
   
    @SuppressWarnings("FieldMayBeFinal")
    private double interestRate;
    private final double OVERDRAFT_FEE = 30.0;

    // Constructor
    public CheckingAccount(double interestRate) {
        super();
        this.interestRate = interestRate;
    }


    // Required Method
    public void processWithdrawal(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal failed: Invalid amount.");
            return;
        }

        balance -= amount;

        if (balance < 0) {
            balance -= OVERDRAFT_FEE;
            System.out.println("Overdraft! An overdraft fee of $" + OVERDRAFT_FEE + " has been applied.");
        }

        System.out.println("Current Balance: $" + balance);
    }


    // Required Method
    public void displayAccont() {
        accountSummary();
        System.out.println("Interest Rate: " + interestRate + "%");
    }
}
    
    
