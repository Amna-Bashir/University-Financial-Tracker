# University Student Financial Tracker

A console-based Java application designed to help university students manage their personal finances.

The University Student Financial Tracker allows users to create an account, manage their balance, set budgets, record expenses and income, track savings goals, and generate monthly or yearly transaction reports.

This project demonstrates object-oriented programming concepts in Java, including classes, encapsulation, constructors, arrays, methods, conditional logic, and user input handling.

---

## Features

### 💰 Account Management
- Create a financial account with a custom account name.
- Set a starting balance.
- Configure a tax rate.
- Deposit money with automatic tax calculation.
- Withdraw money while checking available funds.
- View the current account balance.

### 🔐 Password Protection
- Create a custom banking password.
- Generate a random password.
- Password verification is required before accessing banking functions.

### 📊 Budget Management
- Create multiple budget categories.
- Set a spending limit for each category.
- Set a savings goal for each category.
- Track spending against the budget.
- Receive warnings when approaching a budget limit.
- Receive alerts when a budget has been exceeded.
- Calculate savings progress.

### 🧾 Transaction Tracking
- Record individual expenses.
- Associate transactions with budget categories.
- Record transaction dates.
- Track monthly and yearly transactions.

### 💵 Income Tracking
Income can be organized into categories such as:

- Savings
- Investments
- RESP
- Government Loans
- Scholarships
- Bursaries
- Grants
- Employment
- Family Contributions
- Gifts
- Allowance

### 🏷️ Expense Categories

The application supports common university student expenses, including:

- School Fees
- Housing
- Transportation
- Travel
- Lifestyle
- Savings & Investments
- Financial Assistance
- Income

### 📈 Financial Reports
- View budget summaries.
- View income summaries.
- View account information.
- View monthly transaction reports.
- View yearly transaction reports.
- Identify the category with the highest savings.

---

## Project Structure

```text
UniversityStudentFinancialTracker/
│
├── README.md
├── .gitignore
│
└── src/
    ├── UniversityStudentFinancialTracker.java
    ├── Account.java
    ├── Budget.java
    ├── Category.java
    ├── Transaction.java
    └── Report.java