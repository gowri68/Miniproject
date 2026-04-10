import java.util.*;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

// Transaction class
class Transaction {
    double amount;
    String currency;
    LocalDate date;

    Transaction(double amount, String currency, LocalDate date) {
        this.amount = amount;
        this.currency = currency;
        this.date = date;
    }
}

// Currency Converter
class CurrencyConverter {
    static double convertToINR(double amount, String currency) {
        switch (currency.toUpperCase()) {
            case "USD": return amount * 83;
            case "EUR": return amount * 90;
            case "INR": return amount;
            default: return amount;
        }
    }
}

// Reminder class
class Reminder {

    static void checkDueDate(LocalDate dueDate) {
        LocalDate today = LocalDate.now();
        long days = ChronoUnit.DAYS.between(today, dueDate);

        System.out.println("\n📅 Today: " + today);
        System.out.println("📅 Due Date: " + dueDate);

        if (days <= 3 && days >= 0) {
            System.out.println("⚠ URGENT: Payment due in " + days + " days (Due: " + dueDate + ")");
        } else if (days < 0) {
            System.out.println("❌ OVERDUE! Due date was: " + dueDate);
        } else {
            System.out.println("✔ No urgent payment. Due on: " + dueDate);
        }
    }

    static void checkUrgentOnly(LocalDate dueDate) {
        LocalDate today = LocalDate.now();
        long days = ChronoUnit.DAYS.between(today, dueDate);

        if (days <= 3 && days >= 0) {
            System.out.println("🔥 URGENT PAYMENT!");
            System.out.println("Due in " + days + " days");
            System.out.println("📅 Due Date: " + dueDate);
        } else {
            System.out.println("No urgent payments right now.");
        }
    }
}

// Main class
public class CreditCardSystem {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Transaction> list = new ArrayList<>();
        LocalDate dueDate = null;

        int choice;

        do {
            System.out.println("\n===== CREDIT CARD SYSTEM =====");
            System.out.println("1. Add Transaction");
            System.out.println("2. View History");
            System.out.println("3. View Total (INR)");
            System.out.println("4. Set Payment Due Date");
            System.out.println("5. Check Payment Reminder");
            System.out.println("6. Check Urgent Payments Only");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");

            while (!sc.hasNextInt()) {
                System.out.println("❌ Enter valid number!");
                sc.next();
            }

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter amount: ");
                    double amount = sc.nextDouble();

                    System.out.print("Enter currency (INR/USD/EUR): ");
                    String currency = sc.next();

                    list.add(new Transaction(amount, currency, LocalDate.now()));
                    System.out.println("✅ Transaction Added");
                    break;

                case 2:
                    if (list.isEmpty()) {
                        System.out.println("No transactions found.");
                    } else {
                        for (Transaction t : list) {
                            System.out.println("Amount: " + t.amount + " " + t.currency +
                                    " | Date: " + t.date);
                        }
                    }
                    break;

                case 3:
                    double total = 0;
                    for (Transaction t : list) {
                        total += CurrencyConverter.convertToINR(t.amount, t.currency);
                    }
                    System.out.println("💰 Total Bill in INR: ₹" + total);
                    break;

                case 4:
                    System.out.print("Enter due date (YYYY-MM-DD): ");
                    String inputDate = sc.next();
                    try {
                        dueDate = LocalDate.parse(inputDate);
                        System.out.println("✅ Due date set: " + dueDate);
                    } catch (Exception e) {
                        System.out.println("❌ Invalid date format!");
                    }
                    break;

                case 5:
                    if (dueDate == null) {
                        System.out.println("⚠ First set due date!");
                    } else {
                        Reminder.checkDueDate(dueDate);
                    }
                    break;

                case 6:
                    if (dueDate == null) {
                        System.out.println("⚠ First set due date!");
                    } else {
                        Reminder.checkUrgentOnly(dueDate);
                    }
                    break;

                case 7:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("❌ Invalid choice!");
            }

        } while (choice != 7);

        sc.close();
    }
}