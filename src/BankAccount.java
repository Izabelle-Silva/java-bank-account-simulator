public class BankAccount {

    private String accountHolder;
    private String accountNumber;
    private String branchNumber;
    private double balance;

    public BankAccount(
            String accountHolder,
            String accountNumber,
            String branchNumber,
            double initialBalance) {

        this.accountHolder = accountHolder;
        this.accountNumber = accountNumber;
        this.branchNumber = branchNumber;
        this.balance = initialBalance;
    }

    public void checkBalance() {
        System.out.printf("Current balance: € %.2f%n", balance);
    }

    public void deposit(double amount) {

        if (amount > 0) {
            balance += amount;

            System.out.println("Deposit completed successfully.");
            checkBalance();

        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    public void withdraw(double amount) {

        if (amount <= 0) {

            System.out.println("Invalid withdrawal amount.");

        } else if (amount > balance) {

            System.out.println("Insufficient balance.");

        } else {

            balance -= amount;

            System.out.println("Withdrawal completed successfully.");
            checkBalance();
        }
    }

    public void displayAccountDetails() {

        System.out.println("\n=== ACCOUNT DETAILS ===");
        System.out.println("Account holder: " + accountHolder);
        System.out.println("Account number: " + accountNumber);
        System.out.println("Branch number: " + branchNumber);

        checkBalance();
    }
}