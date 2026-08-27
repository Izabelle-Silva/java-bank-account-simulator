import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("=================================");
        System.out.println("      BANK ACCOUNT SIMULATOR");
        System.out.println("=================================");

        System.out.print("Account holder name: ");
        String accountHolder = scanner.nextLine();

        System.out.print("Account number: ");
        String accountNumber = scanner.nextLine();

        System.out.print("Branch number: ");
        String branchNumber = scanner.nextLine();

        System.out.print("Initial balance: € ");
        double initialBalance = Double.parseDouble(scanner.nextLine());

        BankAccount account = new BankAccount(
                accountHolder,
                accountNumber,
                branchNumber,
                initialBalance
        );

        int option;

        do {

            System.out.println("\n===== MENU =====");
            System.out.println("1 - Account details");
            System.out.println("2 - Check balance");
            System.out.println("3 - Deposit");
            System.out.println("4 - Withdraw");
            System.out.println("5 - Exit");

            System.out.print("Choose an option: ");
            option = Integer.parseInt(scanner.nextLine());

            switch (option) {

                case 1:
                    account.displayAccountDetails();
                    break;

                case 2:
                    account.checkBalance();
                    break;

                case 3:
                    System.out.print("Deposit amount: € ");
                    double depositAmount = Double.parseDouble(scanner.nextLine());

                    account.deposit(depositAmount);
                    break;

                case 4:
                    System.out.print("Withdrawal amount: € ");
                    double withdrawalAmount = Double.parseDouble(scanner.nextLine());

                    account.withdraw(withdrawalAmount);
                    break;

                case 5:
                    System.out.println("Closing the application...");
                    break;

                default:
                    System.out.println("Invalid option.");
            }

        } while (option != 5);

        scanner.close();

        System.out.println("Thank you for using the Bank Account Simulator!");
    }
}