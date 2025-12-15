public class BankTest {
    public static void main(String[] args) {
        // Create a CheckingAccount object
        CheckingAccount account = new CheckingAccount(1.5);

        // Set account details
        account.setFirstName("Ashley");
        account.setLastName("Miltenberger");
        account.setAccountId(181301);


        // Test deposit
        account.deposit(200.00);
        System.out.println("After deposit");
        account.accountSummary();

        System.out.println();

        // Test withdrawal with overdraft
        account.processWithdrawal(250.00);

        System.out.println();

        // Display full account details
        account.displayAccont();
    }
}
