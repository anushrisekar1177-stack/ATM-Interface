import java.util.Scanner;

public class ATM {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BankAccount account = new BankAccount(5000.00);
        int choice;

        System.out.println("=== WELCOME TO JAVA ATM ===");

        do {
            System.out.println("\n1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");

            while (!sc.hasNextInt()) {
                System.out.print("Enter a valid menu number (1-4): ");
                sc.next();
            }

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.printf("Available balance: Rs. %.2f%n", account.getBalance());
                    break;

                case 2:
                    System.out.print("Enter deposit amount: Rs. ");
                    if (!sc.hasNextDouble()) {
                        System.out.println("Invalid amount. Please enter a number.");
                        sc.next();
                        break;
                    }

                    double depositAmount = sc.nextDouble();
                    if (account.deposit(depositAmount)) {
                        System.out.println("Deposit successful.");
                        System.out.printf("Updated balance: Rs. %.2f%n", account.getBalance());
                    } else {
                        System.out.println("Deposit amount must be greater than zero.");
                    }
                    break;

                case 3:
                    System.out.print("Enter withdrawal amount: Rs. ");
                    if (!sc.hasNextDouble()) {
                        System.out.println("Invalid amount. Please enter a number.");
                        sc.next();
                        break;
                    }

                    double withdrawAmount = sc.nextDouble();
                    if (account.withdraw(withdrawAmount)) {
                        System.out.println("Please collect your cash.");
                        System.out.printf("Remaining balance: Rs. %.2f%n", account.getBalance());
                    } else if (withdrawAmount <= 0) {
                        System.out.println("Withdrawal amount must be greater than zero.");
                    } else {
                        System.out.println("Insufficient balance.");
                    }
                    break;

                case 4:
                    System.out.println("Thank you for using Java ATM. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid option. Please choose 1 to 4.");
            }

        } while (choice != 4);

        sc.close();
    }
}
