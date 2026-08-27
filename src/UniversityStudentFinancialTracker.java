import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

/**
 * Main driver for the University Student Financial Tracker.
 *
 * This application allows university students to:
 * - Create a financial account
 * - Track income
 * - Create budgets
 * - Record expenses
 * - Monitor savings goals
 * - View financial summaries
 * - Generate monthly and yearly reports
 */
public class UniversityStudentFinancialTracker {

    private static final Scanner INPUT = new Scanner(System.in);
    private static final Random RANDOM = new Random();

    private static final List<Budget> budgets = new ArrayList<>();
    private static final List<Category> categories = new ArrayList<>();
    private static final List<Transaction> incomeTransactions =
            new ArrayList<>();

    private static final Report report = new Report();

    private static double totalGrossIncome = 0.0;
    private static double totalNetIncome = 0.0;
    private static double totalExpenses = 0.0;

    public static void main(String[] args) {

        displayWelcomeMessage();

        Account account = setupAccount();

        setupCategories();

        displayCategoryInformation();

        setupBudgets();

        enterInitialIncome(account);

        displayIncomeCategories();

        runMainMenu(account);

        INPUT.close();
    }

    /**
     * Displays the welcome message.
     */
    private static void displayWelcomeMessage() {

        System.out.println(
                "\n━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━"
        );

        System.out.println(
                "🎓 Welcome to the University Student Finance Tracker! 🎓"
        );

        System.out.println(
                "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━"
        );

        System.out.println(
                "This application helps university students manage their finances."
        );

        System.out.println("\nYou can:");

        System.out.println("• Track your budget");
        System.out.println("• Set savings goals");
        System.out.println("• Record transactions");
        System.out.println("• Manage income and expenses");
        System.out.println("• View financial reports");

        System.out.println(
                "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━"
        );
    }

    /**
     * Creates the user's account.
     */
    private static Account setupAccount() {

        System.out.print("Enter your account name: ");
        String accountName = INPUT.nextLine();

        String password = setupPassword();

        System.out.print("Enter your starting balance: $");
        double startingBalance = readNonNegativeDouble();

        Account account = new Account(
                accountName,
                startingBalance,
                password
        );

        System.out.print(
                "Enter your tax rate as a decimal "
                        + "(e.g., 0.15 for 15%): "
        );

        double taxRate = readDoubleInRange(0.0, 1.0);

        account.setTaxRate(taxRate);

        System.out.println(
                "\n✅ Account created successfully!"
        );

        return account;
    }

    /**
     * Allows the user to create or generate a password.
     */
    private static String setupPassword() {

        System.out.print(
                "Would you like to create your own password "
                        + "or generate one randomly? (own/random): "
        );

        String option = INPUT.nextLine();

        if (option.equalsIgnoreCase("random")) {

            String characters =
                    "ABCDEFGHIJKLMNOPQRSTUVWXYZ"
                            + "abcdefghijklmnopqrstuvwxyz"
                            + "0123456789@#$!";

            StringBuilder password = new StringBuilder();

            for (int i = 0; i < 8; i++) {

                int index =
                        RANDOM.nextInt(characters.length());

                password.append(
                        characters.charAt(index)
                );
            }

            String generatedPassword =
                    password.toString();

            System.out.println(
                    "🔐 Your randomly generated password is: "
                            + generatedPassword
            );

            System.out.println(
                    "⚠️ Save this password somewhere safe."
            );

            return generatedPassword;
        }

        System.out.print(
                "Create a password for your account: "
        );

        return INPUT.nextLine();
    }

    /**
     * Creates the application's predefined categories.
     */
    private static void setupCategories() {

        categories.add(new Category("School Fees"));
        categories.add(new Category("Housing"));
        categories.add(new Category("Transportation"));
        categories.add(new Category("Travel"));
        categories.add(new Category("Lifestyle"));

        categories.add(new Category("Savings / Investments"));
        categories.add(new Category("Financial Assistance"));
        categories.add(new Category("Other Income"));
    }

    /**
     * Displays the expense categories and supported keywords.
     */
    private static void displayCategoryInformation() {

        System.out.println(
                "\n━━━━━━━ Expense Categories ━━━━━━━"
        );

        System.out.println(
                "School Fees: Tuition, Books, Supplies"
        );

        System.out.println(
                "Housing: Rent, Groceries, Utilities, Mobile Phone"
        );

        System.out.println(
                "Transportation: Bus, Train, Public Transit, "
                        + "Gas, Insurance, Parking, Maintenance, Lease"
        );

        System.out.println(
                "Travel: Conferences, Trips Home, Vacations"
        );

        System.out.println(
                "Lifestyle: Subscription, Internet, Shopping, "
                        + "Going Out, Gym Membership"
        );
    }

    /**
     * Creates user-defined budgets.
     */
    private static void setupBudgets() {

        System.out.println(
                "\n━━━━━━━ Budget Setup ━━━━━━━"
        );

        System.out.print(
                "How many budget items do you want to create? "
        );

        int numberOfBudgets = readPositiveInt();

        for (int i = 0; i < numberOfBudgets; i++) {

            System.out.println(
                    "\nBudget Item " + (i + 1)
            );

            System.out.print(
                    "Enter category name: "
            );

            String categoryName = INPUT.nextLine();

            System.out.print(
                    "Enter budget limit: $"
            );

            double limit =
                    readNonNegativeDouble();

            System.out.print(
                    "Enter savings goal: $"
            );

            double savingsGoal =
                    readNonNegativeDouble();

            Budget budget =
                    new Budget(
                            categoryName,
                            limit,
                            savingsGoal
                    );

            budgets.add(budget);

            /*
             * Create a matching category for this user-defined budget
             * if one does not already exist.
             */
            if (findCategory(categoryName) == null) {
                categories.add(
                        new Category(categoryName)
                );
            }
        }

        System.out.println(
                "\n✅ All budget categories have been created."
        );
    }

    /**
     * Allows the user to enter income before entering the main menu.
     */
    private static void enterInitialIncome(Account account) {

        while (true) {

            System.out.print(
                    "\nWould you like to enter income? (yes/no): "
            );

            String answer = INPUT.nextLine();

            if (!answer.equalsIgnoreCase("yes")) {
                break;
            }

            addIncome(account);
        }
    }

    /**
     * Adds an income transaction.
     */
    private static void addIncome(Account account) {

        System.out.print(
                "Enter income description: "
        );

        String description = INPUT.nextLine();

        System.out.print(
                "Enter income amount: $"
        );

        double amount =
                readPositiveDouble();

        Transaction transaction =
                new Transaction(
                        description,
                        amount,
                        true,
                        0.0
                );

        double tax =
                account.calculateTax(amount);

        double netIncome =
                account.deposit(amount);

        totalGrossIncome += amount;
        totalNetIncome += netIncome;

        incomeTransactions.add(transaction);

        Category category =
                findIncomeCategory(description);

        if (category != null) {
            category.addIncome(transaction);
        }

        System.out.printf(
                "✅ Gross income: $%.2f%n",
                amount
        );

        System.out.printf(
                "Tax: $%.2f%n",
                tax
        );

        System.out.printf(
                "Net income deposited: $%.2f%n",
                netIncome
        );
    }

    /**
     * Displays supported income categories.
     */
    private static void displayIncomeCategories() {

        System.out.println(
                "\n━━━━━━━ Income Categories ━━━━━━━"
        );

        System.out.println(
                "Savings / Investments:"
        );

        System.out.println(
                "• Savings"
                        + "\n• Investments"
                        + "\n• RESP"
        );

        System.out.println(
                "\nFinancial Assistance:"
        );

        System.out.println(
                "• Government Loans"
                        + "\n• Scholarships"
                        + "\n• Bursaries"
                        + "\n• Grants"
        );

        System.out.println(
                "\nOther Income:"
        );

        System.out.println(
                "• Job"
                        + "\n• Family Contributions"
                        + "\n• Gifts"
                        + "\n• Allowance"
        );
    }

    /**
     * Runs the main menu.
     */
    private static void runMainMenu(Account account) {

        boolean running = true;

        while (running) {

            displayMainMenu();

            int choice =
                    readIntInRange(1, 5);

            switch (choice) {

                case 1:
                    recordExpense(account);
                    break;

                case 2:
                    bankingMenu(account);
                    break;

                case 3:
                    displayFinancialSummary(account);
                    break;

                case 4:
                    displayReports();
                    break;

                case 5:
                    displayExitMessage();
                    running = false;
                    break;

                default:
                    System.out.println(
                            "Invalid option."
                    );
            }
        }
    }

    /**
     * Displays the main menu.
     */
    private static void displayMainMenu() {

        System.out.println(
                "\n━━━━━━━━━━━ Main Menu ━━━━━━━━━━━"
        );

        System.out.println(
                "1. Record a Transaction"
        );

        System.out.println(
                "2. Deposit or Withdraw Money"
        );

        System.out.println(
                "3. View Budget & Income Summary"
        );

        System.out.println(
                "4. View Monthly or Yearly Report"
        );

        System.out.println(
                "5. Exit Program"
        );

        System.out.print(
                "Choose an option (1-5): "
        );
    }

    /**
     * Records a new expense.
     */
    private static void recordExpense(Account account) {

        if (budgets.isEmpty()) {

            System.out.println(
                    "❌ No budgets have been created."
            );

            return;
        }

        System.out.print(
                "Enter date of transaction (YYYY/MM/DD): "
        );

        String date =
                INPUT.nextLine();

        System.out.print(
                "Enter amount spent: $"
        );

        double amount =
                readPositiveDouble();

        System.out.println(
                "\nChoose a budget category:"
        );

        for (int i = 0; i < budgets.size(); i++) {

            System.out.println(
                    "[" + (i + 1) + "] "
                            + budgets.get(i).getCategory()
            );
        }

        System.out.print(
                "Enter category number: "
        );

        int categoryIndex =
                readIntInRange(
                        1,
                        budgets.size()
                ) - 1;

        Budget budget =
                budgets.get(categoryIndex);

        if (amount > account.getBalance()) {

            System.out.println(
                    "❌ Transaction cancelled: insufficient funds."
            );

            return;
        }

        System.out.print(
                "Enter duration (monthly/yearly): "
        );

        String duration =
                INPUT.nextLine();

        while (!duration.equalsIgnoreCase("monthly")
                && !duration.equalsIgnoreCase("yearly")) {

            System.out.print(
                    "Please enter monthly or yearly: "
            );

            duration =
                    INPUT.nextLine();
        }

        Transaction expense =
                new Transaction(
                        budget.getCategory(),
                        amount,
                        false,
                        budget.getSavingsGoal()
                );

        boolean successful =
                account.withdraw(amount);

        if (!successful) {

            System.out.println(
                    "❌ Transaction could not be completed."
            );

            return;
        }

        budget.addSpending(amount);

        totalExpenses += amount;

        Category category =
                findCategory(
                        budget.getCategory()
                );

        if (category != null) {
            category.addExpense(expense);
        }

        report.addReport(
                date,
                amount,
                budget.getCategory(),
                duration
        );

        System.out.printf(
                "✅ $%.2f spent in %s.%n",
                amount,
                budget.getCategory()
        );

        System.out.printf(
                "Remaining account balance: $%.2f%n",
                account.getBalance()
        );

        if (budget.isOverBudget()) {

            System.out.println(
                    "❗ Alert: You are over budget!"
            );

        } else if (budget.isCloseToLimit()) {

            System.out.println(
                    "⚠️ Warning: You're close to your budget limit!"
            );
        }
    }

    /**
     * Handles password-protected banking operations.
     */
    private static void bankingMenu(Account account) {

        System.out.print(
                "\nEnter your password to access your bank: "
        );

        String password =
                INPUT.nextLine();

        if (!account.verifyPassword(password)) {

            System.out.println(
                    "❌ Incorrect password. Access denied."
            );

            return;
        }

        System.out.println(
                "✅ Password verified."
        );

        boolean banking = true;

        while (banking) {

            System.out.println(
                    "\n━━━━━━━ Banking Menu ━━━━━━━"
            );

            System.out.println(
                    "1. Deposit Money"
            );

            System.out.println(
                    "2. Withdraw Money"
            );

            System.out.println(
                    "3. Exit Banking Menu"
            );

            System.out.print(
                    "Choose an option: "
            );

            int choice =
                    readIntInRange(1, 3);

            switch (choice) {

                case 1:
                    depositMoney(account);
                    break;

                case 2:
                    withdrawMoney(account);
                    break;

                case 3:
                    banking = false;
                    break;

                default:
                    System.out.println(
                            "Invalid option."
                    );
            }
        }
    }

    /**
     * Deposits money into the account.
     */
    private static void depositMoney(Account account) {

        System.out.print(
                "Enter amount to deposit: $"
        );

        double amount =
                readPositiveDouble();

        double tax =
                account.calculateTax(amount);

        double deposited =
                account.deposit(amount);

        totalGrossIncome += amount;
        totalNetIncome += deposited;

        System.out.printf(
                "Tax applied: $%.2f%n",
                tax
        );

        System.out.printf(
                "✅ $%.2f deposited.%n",
                deposited
        );

        System.out.printf(
                "New Balance: $%.2f%n",
                account.getBalance()
        );
    }

    /**
     * Withdraws money from the account.
     */
    private static void withdrawMoney(Account account) {

        System.out.print(
                "Enter amount to withdraw: $"
        );

        double amount =
                readPositiveDouble();

        if (account.withdraw(amount)) {

            totalExpenses += amount;

            System.out.printf(
                    "✅ $%.2f withdrawn.%n",
                    amount
            );

            System.out.printf(
                    "Updated Balance: $%.2f%n",
                    account.getBalance()
            );

        } else {

            System.out.println(
                    "❌ Not enough funds."
            );
        }
    }

    /**
     * Displays the financial summary.
     */
    private static void displayFinancialSummary(
            Account account) {

        System.out.println(
                "\n━━━━━━━ Budget Summary ━━━━━━━"
        );

        if (budgets.isEmpty()) {

            System.out.println(
                    "No budgets recorded."
            );

        } else {

            double mostSaved = 0.0;
            String topSaver = "None";

            for (Budget budget : budgets) {

                budget.displayBudgetInfo();

                System.out.println();

                double saved =
                        budget.getRemainingAmount();

                if (saved > mostSaved) {

                    mostSaved = saved;
                    topSaver =
                            budget.getCategory();
                }
            }

            System.out.printf(
                    "🎯 Most remaining budget: %s ($%.2f)%n",
                    topSaver,
                    mostSaved
            );
        }

        System.out.println(
                "\n━━━━━━━ Income Summary ━━━━━━━"
        );

        if (incomeTransactions.isEmpty()) {

            System.out.println(
                    "No income recorded."
            );

        } else {

            for (Transaction transaction :
                    incomeTransactions) {

                System.out.printf(
                        "- %s: $%.2f%n",
                        transaction.getDescription(),
                        transaction.getIncomeAmount()
                );
            }
        }

        System.out.printf(
                "Gross Income: $%.2f%n",
                totalGrossIncome
        );

        System.out.printf(
                "Net Income After Tax: $%.2f%n",
                totalNetIncome
        );

        System.out.println(
                "\n━━━━━━━ Account Summary ━━━━━━━"
        );

        System.out.println(
                "Account: "
                        + account.getAccountName()
        );

        System.out.printf(
                "Current Balance: $%.2f%n",
                account.getBalance()
        );

        System.out.printf(
                "Total Expenses: $%.2f%n",
                totalExpenses
        );
    }

    /**
     * Displays monthly or yearly reports.
     */
    private static void displayReports() {

        System.out.println(
                "\n━━━━━━━ Transaction Reports ━━━━━━━"
        );

        System.out.println(
                "1. Monthly Report"
        );

        System.out.println(
                "2. Yearly Report"
        );

        System.out.print(
                "Choose a report: "
        );

        int choice =
                readIntInRange(1, 2);

        if (choice == 1) {

            report.printMonthlyReport();

        } else {

            report.printYearlyReport();
        }
    }

    /**
     * Finds an expense category by name.
     */
    private static Category findCategory(
            String name) {

        for (Category category : categories) {

            if (category.getName()
                    .equalsIgnoreCase(name)) {

                return category;
            }
        }

        return null;
    }

    /**
     * Determines the appropriate income category.
     */
    private static Category findIncomeCategory(
            String description) {

        if (description.equalsIgnoreCase("savings")
                || description.equalsIgnoreCase("investments")
                || description.equalsIgnoreCase("RESP")) {

            return findCategory(
                    "Savings / Investments"
            );
        }

        if (description.equalsIgnoreCase("government loans")
                || description.equalsIgnoreCase("scholarships")
                || description.equalsIgnoreCase("bursaries")
                || description.equalsIgnoreCase("grants")) {

            return findCategory(
                    "Financial Assistance"
            );
        }

        if (description.equalsIgnoreCase("job")
                || description.equalsIgnoreCase("family contributions")
                || description.equalsIgnoreCase("gifts")
                || description.equalsIgnoreCase("allowance")) {

            return findCategory(
                    "Other Income"
            );
        }

        return null;
    }

    /**
     * Displays an exit message and financial tip.
     */
    private static void displayExitMessage() {

        String[] tips = {

                "💡 Finance Tip: Always save before you spend.",

                "💡 Finance Tip: Budgeting gives you financial freedom.",

                "💡 Finance Tip: Small savings can become big savings.",

                "💡 Finance Tip: Track your money and plan for your future.",

                "💡 Finance Tip: Don't spend more than you make.",

                "💡 Finance Tip: Invest in yourself.",

                "💡 Finance Tip: Credit can be your friend or your enemy.",

                "💡 Finance Tip: Keep your expenses under control."
        };

        String tip =
                tips[RANDOM.nextInt(tips.length)];

        System.out.println(
                "\n" + tip
        );

        System.out.println(
                "\n━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━"
        );

        System.out.println(
                "🎓 Thank you for using the "
                        + "University Student Finance Tracker!"
        );

        System.out.println(
                "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━"
        );
    }

    /**
     * Reads a positive integer.
     */
    private static int readPositiveInt() {

        while (true) {

            try {

                int value =
                        Integer.parseInt(
                                INPUT.nextLine()
                        );

                if (value > 0) {
                    return value;
                }

                System.out.print(
                        "Enter a number greater than 0: "
                );

            } catch (NumberFormatException e) {

                System.out.print(
                        "Invalid input. Enter a whole number: "
                );
            }
        }
    }

    /**
     * Reads a positive decimal number.
     */
    private static double readPositiveDouble() {

        while (true) {

            try {

                double value =
                        Double.parseDouble(
                                INPUT.nextLine()
                        );

                if (value > 0) {
                    return value;
                }

                System.out.print(
                        "Enter an amount greater than 0: $"
                );

            } catch (NumberFormatException e) {

                System.out.print(
                        "Invalid amount. Enter a number: $"
                );
            }
        }
    }

    /**
     * Reads a non-negative decimal number.
     */
    private static double readNonNegativeDouble() {

        while (true) {

            try {

                double value =
                        Double.parseDouble(
                                INPUT.nextLine()
                        );

                if (value >= 0) {
                    return value;
                }

                System.out.print(
                        "Enter a value of 0 or greater: "
                );

            } catch (NumberFormatException e) {

                System.out.print(
                        "Invalid input. Enter a number: "
                );
            }
        }
    }

    /**
     * Reads a decimal value within a range.
     */
    private static double readDoubleInRange(
            double minimum,
            double maximum) {

        while (true) {

            try {

                double value =
                        Double.parseDouble(
                                INPUT.nextLine()
                        );

                if (value >= minimum
                        && value <= maximum) {

                    return value;
                }

                System.out.printf(
                        "Enter a value between %.2f and %.2f: ",
                        minimum,
                        maximum
                );

            } catch (NumberFormatException e) {

                System.out.print(
                        "Invalid input. Enter a number: "
                );
            }
        }
    }

    /**
     * Reads an integer within a specified range.
     */
    private static int readIntInRange(
            int minimum,
            int maximum) {

        while (true) {

            try {

                int value =
                        Integer.parseInt(
                                INPUT.nextLine()
                        );

                if (value >= minimum
                        && value <= maximum) {

                    return value;
                }

                System.out.printf(
                        "Enter a number between %d and %d: ",
                        minimum,
                        maximum
                );

            } catch (NumberFormatException e) {

                System.out.print(
                        "Invalid input. Enter a whole number: "
                );
            }
        }
    }
}