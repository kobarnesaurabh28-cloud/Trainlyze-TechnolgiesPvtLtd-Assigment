import java.util.Scanner;

/** Console menu for the banking application. */
public class BankingApp {

    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        printBanner("WELCOME TO SIMPLE BANK");
        String name = readRequired("Enter your name: ");
        String id = readRequired("Enter your customer ID: ");
        BankAccount account = new BankAccount(id, name);

        System.out.println("\nHello " + account.getCustomerName()
                + " (ID: " + account.getCustomerId() + ")");

        String choice;
        do {
            printMenu();
            choice = readLine("Choose an option: ").toUpperCase();

            switch (choice) {
                case "A":
                    System.out.printf("Current balance: Rs. %.2f%n", account.getBalance());
                    break;
                case "B":
                    double depositAmount = readAmount("Amount to deposit: ");
                    if (account.deposit(depositAmount)) {
                        printBanner("DEPOSIT SUCCESSFUL");
                    } else {
                        System.out.println("Error: amount must be greater than zero.");
                    }
                    break;
                case "C":
                    double withdrawAmount = readAmount("Amount to withdraw: ");
                    if (account.withdraw(withdrawAmount)) {
                        printBanner("WITHDRAWAL SUCCESSFUL");
                    } else if (withdrawAmount > account.getBalance()) {
                        System.out.printf("Error: insufficient balance. Available: Rs. %.2f%n",
                                account.getBalance());
                    } else {
                        System.out.println("Error: amount must be greater than zero.");
                    }
                    break;
                case "D":
                    System.out.println("Previous transaction: " + account.getPreviousTransaction());
                    break;
                case "E":
                    printBanner("THANK YOU FOR BANKING WITH US");
                    break;
                default:
                    System.out.println("Invalid option. Please enter A, B, C, D or E.");
            }
        } while (!choice.equals("E"));
    }

    private static void printMenu() {
        System.out.println("\nA. Check Balance");
        System.out.println("B. Deposit");
        System.out.println("C. Withdraw");
        System.out.println("D. Previous Transaction");
        System.out.println("E. Exit");
    }

    private static void printBanner(String text) {
        System.out.println("=====================================");
        System.out.println("  " + text);
        System.out.println("=====================================");
    }

    private static String readLine(String prompt) {
        System.out.print(prompt);
        if (!sc.hasNextLine()) {   // input stream closed (Ctrl+D / Ctrl+Z)
            System.out.println("\nInput closed. Exiting.");
            System.exit(0);
        }
        return sc.nextLine().trim();
    }

    private static String readRequired(String prompt) {
        String value = readLine(prompt);
        while (value.isEmpty()) {
            System.out.println("This field cannot be empty.");
            value = readLine(prompt);
        }
        return value;
    }

    // keeps asking until the user types a number
    private static double readAmount(String prompt) {
        while (true) {
            try {
                double amount = Double.parseDouble(readLine(prompt));
                if (Double.isFinite(amount)) {
                    return amount;
                }
            } catch (NumberFormatException e) {
                // fall through to the message below
            }
            System.out.println("Please enter a valid number.");
        }
    }
}
