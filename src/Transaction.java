/**
 * Represents a single financial transaction.
 *
 * A transaction can be either income or an expense.
 */
public class Transaction {

    private final String description;
    private final double amount;
    private final boolean income;
    private final double savingsGoal;

    /**
     * Creates a new transaction.
     *
     * @param description transaction description
     * @param amount transaction amount
     * @param income true if the transaction is income
     * @param savingsGoal savings goal associated with the transaction
     */
    public Transaction(
            String description,
            double amount,
            boolean income,
            double savingsGoal) {

        this.description = description;
        this.amount = amount;
        this.income = income;
        this.savingsGoal = savingsGoal;
    }

    public String getDescription() {
        return description;
    }

    public double getAmount() {
        return amount;
    }

    public boolean isIncome() {
        return income;
    }

    public double getSavingsGoal() {
        return savingsGoal;
    }

    public double getExpenseAmount() {
        return income ? 0.0 : amount;
    }

    public double getIncomeAmount() {
        return income ? amount : 0.0;
    }

    @Override
    public String toString() {

        if (income) {
            return String.format(
                    "%s | Income: $%.2f",
                    description.toUpperCase(),
                    amount
            );
        }

        return String.format(
                "%s | Expense: $%.2f",
                description.toUpperCase(),
                amount
        );
    }
}