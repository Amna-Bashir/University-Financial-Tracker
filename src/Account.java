/**
 * Represents the user's bank account.
 *
 * Handles:
 * - Account balance
 * - Deposits
 * - Withdrawals
 * - Tax calculations
 * - Password authentication
 */
public class Account {

    private final String accountName;
    private final String password;

    private double balance;
    private double taxRate;

    /**
     * Creates a new account.
     *
     * @param accountName account name
     * @param startingBalance starting balance
     * @param password account password
     */
    public Account(
            String accountName,
            double startingBalance,
            String password) {

        this.accountName = accountName;
        this.balance = Math.max(0.0, startingBalance);
        this.password = password;
        this.taxRate = 0.0;
    }

    public String getAccountName() {
        return accountName;
    }

    public double getBalance() {
        return balance;
    }

    public double getTaxRate() {
        return taxRate;
    }

    /**
     * Sets the account tax rate.
     *
     * @param rate tax rate as a decimal
     * @return true if the rate is valid
     */
    public boolean setTaxRate(double rate) {

        if (rate >= 0.0 && rate <= 1.0) {
            taxRate = rate;
            return true;
        }

        return false;
    }

    /**
     * Checks whether a password is correct.
     *
     * @param enteredPassword password entered by the user
     * @return true if the password matches
     */
    public boolean verifyPassword(String enteredPassword) {

        return password.equals(enteredPassword);
    }

    /**
     * Deposits income after tax.
     *
     * @param amount gross income
     * @return amount deposited after tax
     */
    public double deposit(double amount) {

        if (amount <= 0) {
            return 0.0;
        }

        double tax = amount * taxRate;
        double depositedAmount = amount - tax;

        balance += depositedAmount;

        return depositedAmount;
    }

    /**
     * Withdraws money if sufficient funds are available.
     *
     * @param amount amount to withdraw
     * @return true if withdrawal was successful
     */
    public boolean withdraw(double amount) {

        if (amount <= 0 || amount > balance) {
            return false;
        }

        balance -= amount;

        return true;
    }

    /**
     * Calculates the tax amount for a gross income value.
     *
     * @param amount gross income
     * @return tax amount
     */
    public double calculateTax(double amount) {

        if (amount <= 0) {
            return 0.0;
        }

        return amount * taxRate;
    }
}