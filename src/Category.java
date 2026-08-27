import java.util.ArrayList;
import java.util.List;

/**
 * Represents a financial category.
 *
 * Categories group related transactions together.
 */
public class Category {

    private final String name;

    private final List<Transaction> expenses;
    private final List<Transaction> incomes;

    /**
     * Creates a new category.
     *
     * @param name category name
     */
    public Category(String name) {
        this.name = name;
        this.expenses = new ArrayList<>();
        this.incomes = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    /**
     * Adds an expense to this category.
     *
     * @param transaction expense transaction
     */
    public void addExpense(Transaction transaction) {

        if (transaction != null && !transaction.isIncome()) {
            expenses.add(transaction);
        }
    }

    /**
     * Adds an income transaction to this category.
     *
     * @param transaction income transaction
     */
    public void addIncome(Transaction transaction) {

        if (transaction != null && transaction.isIncome()) {
            incomes.add(transaction);
        }
    }

    /**
     * Calculates the total amount spent in this category.
     *
     * @return total expenses
     */
    public double getTotalExpenses() {

        double total = 0.0;

        for (Transaction transaction : expenses) {
            total += transaction.getExpenseAmount();
        }

        return total;
    }

    /**
     * Calculates the total income in this category.
     *
     * @return total income
     */
    public double getTotalIncome() {

        double total = 0.0;

        for (Transaction transaction : incomes) {
            total += transaction.getIncomeAmount();
        }

        return total;
    }

    /**
     * Displays all expense transactions in this category.
     */
    public void displayExpenses() {

        System.out.println("\nCategory: " + name);

        if (expenses.isEmpty()) {
            System.out.println("No expenses recorded.");
            return;
        }

        for (int i = 0; i < expenses.size(); i++) {
            System.out.println(
                    (i + 1) + ". " + expenses.get(i)
            );
        }

        System.out.printf(
                "Total Expenses: $%.2f%n",
                getTotalExpenses()
        );
    }

    /**
     * Displays all income transactions in this category.
     */
    public void displayIncome() {

        System.out.println("\nCategory: " + name);

        if (incomes.isEmpty()) {
            System.out.println("No income recorded.");
            return;
        }

        for (int i = 0; i < incomes.size(); i++) {
            System.out.println(
                    (i + 1) + ". " + incomes.get(i)
            );
        }

        System.out.printf(
                "Total Income: $%.2f%n",
                getTotalIncome()
        );
    }
}