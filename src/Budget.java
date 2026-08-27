/**
 * Represents a spending budget and savings goal.
 */
public class Budget {

    private final String category;
    private final double limit;
    private final double savingsGoal;

    private double spent;

    /**
     * Creates a new budget.
     *
     * @param category category name
     * @param limit spending limit
     * @param savingsGoal savings goal
     */
    public Budget(
            String category,
            double limit,
            double savingsGoal) {

        this.category = category;
        this.limit = Math.max(0.0, limit);
        this.savingsGoal = Math.max(0.0, savingsGoal);
        this.spent = 0.0;
    }

    public String getCategory() {
        return category;
    }

    public double getLimit() {
        return limit;
    }

    public double getSpent() {
        return spent;
    }

    public double getSavingsGoal() {
        return savingsGoal;
    }

    /**
     * Adds spending to the budget.
     *
     * @param amount amount spent
     */
    public void addSpending(double amount) {

        if (amount > 0) {
            spent += amount;
        }
    }

    /**
     * Checks whether the budget has been exceeded.
     *
     * @return true if spending exceeds the limit
     */
    public boolean isOverBudget() {

        return spent > limit;
    }

    /**
     * Checks whether spending has reached 80% of the limit.
     *
     * @return true if spending is close to the limit
     */
    public boolean isCloseToLimit() {

        return spent >= limit * 0.80;
    }

    /**
     * Calculates the amount remaining in the budget.
     *
     * @return remaining budget
     */
    public double getRemainingAmount() {

        return Math.max(0.0, limit - spent);
    }

    /**
     * Calculates savings progress.
     *
     * @return savings progress as a percentage
     */
    public double getSavingsProgress() {

        if (savingsGoal <= 0) {
            return 0.0;
        }

        return (getRemainingAmount() / savingsGoal) * 100.0;
    }

    /**
     * Displays budget information.
     */
    public void displayBudgetInfo() {

        System.out.println(
                "Category: " + category
        );

        System.out.printf(
                "Budget Limit: $%.2f%n",
                limit
        );

        System.out.printf(
                "Spent: $%.2f%n",
                spent
        );

        System.out.printf(
                "Remaining: $%.2f%n",
                getRemainingAmount()
        );

        System.out.printf(
                "Savings Goal: $%.2f%n",
                savingsGoal
        );

        if (savingsGoal > 0) {

            System.out.printf(
                    "Savings Progress: %.1f%%%n",
                    getSavingsProgress()
            );
        }

        if (isOverBudget()) {

            System.out.println(
                    "❗ You are over budget!"
            );

        } else if (isCloseToLimit()) {

            System.out.println(
                    "⚠️ You are getting close to your budget limit!"
            );
        }
    }
}