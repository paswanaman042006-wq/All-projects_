import java.util.*;
import java.io.*;

class Expense {
    double amount;
    String category, date;

    Expense(double amount, String category, String date) {
        this.amount = amount;
        this.category = category;
        this.date = date;
    }

    public String toString() {
        return amount + "," + category + "," + date;
    }
}

public class ExpenseTracker {

    static ArrayList<Expense> list = new ArrayList<>();
    static String file = "expenses.txt";

    static void addExpense(double amt, String cat, String date) {
        list.add(new Expense(amt, cat, date));
    }

    static void display() {
        System.out.println("\nAll Expenses:");
        for (Expense e : list)
            System.out.println("₹" + e.amount + " | " + e.category + " | " + e.date);
    }

    static void monthlyReport(String month) {
        double total = 0;
        for (Expense e : list)
            if (e.date.equals(month))
                total += e.amount;

        System.out.println("Total Expense in " + month + " = ₹" + total);
    }

    static void highestCategory() {
        HashMap<String, Double> map = new HashMap<>();

        for (Expense e : list)
            map.put(e.category, map.getOrDefault(e.category, 0.0) + e.amount);

        String maxCat = "";
        double max = 0;

        for (String c : map.keySet()) {
            if (map.get(c) > max) {
                max = map.get(c);
                maxCat = c;
            }
        }

        System.out.println("Highest Expense Category: " + maxCat);
    }

    static void save() throws Exception {
        FileWriter fw = new FileWriter(file);

        for (Expense e : list)
            fw.write(e + "\n");

        fw.close();
    }

    static void load() throws Exception {
        File f = new File(file);

        if (!f.exists())
            return;

        Scanner sc = new Scanner(f);

        while (sc.hasNextLine()) {
            String d[] = sc.nextLine().split(",");
            list.add(new Expense(
                    Double.parseDouble(d[0]), d[1], d[2]));
        }

        sc.close();
    }

    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);

        load();

        System.out.print("Enter number of expenses: ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 1; i <= n; i++) {

            System.out.print("Amount: ");
            double amt = sc.nextDouble();
            sc.nextLine();

            System.out.print("Category: ");
            String cat = sc.nextLine();

            System.out.print("Date (MM/YYYY): ");
            String date = sc.nextLine();

            addExpense(amt, cat, date);
        }

        display();

        System.out.print("\nEnter month for report: ");
        String month = sc.nextLine();

        monthlyReport(month);
        highestCategory();
        save();

        System.out.println("Data Saved Successfully");

        sc.close();
    }
}