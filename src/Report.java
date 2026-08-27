import java.util.ArrayList;
import java.util.List;

/**
 * Manages monthly and yearly transaction reports.
 */
public class Report {

    private final List<String> monthlyReport;
    private final List<String> yearlyReport;

    /**
     * Creates an empty report.
     */
    public Report() {

        monthlyReport = new ArrayList<>();
        yearlyReport = new ArrayList<>();
    }

    /**
     * Adds a transaction to the appropriate report.
     *
     * @param date transaction date
     * @param amount transaction amount
     * @param item transaction description
     * @param duration monthly or yearly
     */
    public void addReport(
            String date,
            double amount,
            String item,
            String duration) {

        String entry = String.format(
                "Item: %s | Date: %s | Amount: $%.2f",
                item.toUpperCase(),
                date,
                amount
        );

        if (duration.equalsIgnoreCase("monthly")) {

            monthlyReport.add(entry);

        } else if (duration.equalsIgnoreCase("yearly")) {

            yearlyReport.add(entry);
        }
    }

    /**
     * Displays the monthly transaction report.
     */
    public void printMonthlyReport() {

        System.out.println(
                "\n━━━━━━━ Monthly Transaction Report ━━━━━━━"
        );

        if (monthlyReport.isEmpty()) {

            System.out.println(
                    "No monthly transactions recorded."
            );

            return;
        }

        for (String entry : monthlyReport) {
            System.out.println(entry);
        }
    }

    /**
     * Displays the yearly transaction report.
     */
    public void printYearlyReport() {

        System.out.println(
                "\n━━━━━━━ Yearly Transaction Report ━━━━━━━"
        );

        if (yearlyReport.isEmpty()) {

            System.out.println(
                    "No yearly transactions recorded."
            );

            return;
        }

        for (String entry : yearlyReport) {
            System.out.println(entry);
        }
    }
}