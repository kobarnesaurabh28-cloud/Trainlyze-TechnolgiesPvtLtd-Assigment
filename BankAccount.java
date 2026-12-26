/** Holds the data of one customer and the operations allowed on it. */
public class BankAccount {

    private final String customerId;
    private String customerName;
    private double balance;
    private String previousTransaction = "No transactions yet.";

    public BankAccount(String customerId, String customerName) {
        this.customerId = customerId;
        this.customerName = customerName;
    }

    public String getCustomerId() {
        return customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        // ignore blank names so the account always has a valid one
        if (customerName != null && !customerName.trim().isEmpty()) {
            this.customerName = customerName.trim();
        }
    }

    public double getBalance() {
        return balance;
    }

    public String getPreviousTransaction() {
        return previousTransaction;
    }

    /** Returns false if the amount is not a positive number. */
    public boolean deposit(double amount) {
        if (!isValidAmount(amount)) {
            return false;
        }
        balance += amount;
        previousTransaction = String.format("Deposited Rs. %.2f", amount);
        return true;
    }

    /** Returns false if the amount is invalid or more than the balance. */
    public boolean withdraw(double amount) {
        if (!isValidAmount(amount) || amount > balance) {
            return false;
        }
        balance -= amount;
        previousTransaction = String.format("Withdrawn Rs. %.2f", amount);
        return true;
    }

    private boolean isValidAmount(double amount) {
        return amount > 0 && Double.isFinite(amount);
    }
}
