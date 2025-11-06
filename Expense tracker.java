Expense Tracker

package expencetracker.java;

import java.util.*;

public class ExpenseTracker {
    private static ArrayList<Expense> expenses = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n--- Personal Expense Tracker ---");
            System.out.println("1. Add Expense");
            System.out.println("2. View Expenses");
            System.out.println("3. View Summary");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch(choice) {
                case 1 -> addExpense();
                case 2 -> viewExpenses();
                case 3 -> viewSummary();
                case 4 -> System.out.println("Exiting... Thank you!");
                default -> System.out.println("Invalid choice! Try again.");
            }
        } while(choice != 4);
    }

    public static void addExpense() {
        System.out.print("Enter date (DD/MM/YYYY): ");
        String date = sc.nextLine();
        System.out.print("Enter category (Food/Travel/Bills/etc): ");
        String category = sc.nextLine();
        System.out.print("Enter amount: ");
        double amount = sc.nextDouble();
        sc.nextLine();
        System.out.print("Enter description: ");
        String desc = sc.nextLine();

        expenses.add(new Expense(date, category, amount, desc));
        System.out.println("Expense added successfully!");
    }

    public static void viewExpenses() {
        if(expenses.isEmpty()) {
            System.out.println("No expenses recorded!");
        } else {
            System.out.println("\n--- Expense List ---");
            for(Expense e : expenses)
                System.out.println(e);
        }
    }

    public static void viewSummary() {
        if(expenses.isEmpty()) {
            System.out.println("No data to summarize.");
            return;
        }

        HashMap<String, Double> categorySum = new HashMap<>();
        double total = 0;
        for(Expense e : expenses) {
            total += e.getAmount();
            categorySum.put(e.getCategory(),
                categorySum.getOrDefault(e.getCategory(), 0.0) + e.getAmount());
        }

        System.out.println("\n--- Expense Summary ---");
        for(String cat : categorySum.keySet())
            System.out.println(cat + ": Rs." + categorySum.get(cat));
        System.out.println("Total Expenses: Rs." +total;
    }
}
