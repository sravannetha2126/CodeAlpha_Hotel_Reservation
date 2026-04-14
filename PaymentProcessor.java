import java.util.Scanner;

public class PaymentProcessor {
    public static boolean processPayment(double amount, Scanner scanner) {
        System.out.println("\n--- Payment Gateway ---");
        System.out.printf("Total Amount Due: $%.2f%n", amount);
        System.out.print("Enter amount to pay (or 0 to cancel): $");
        
        try {
            double amountPaid = Double.parseDouble(scanner.nextLine());
            if (amountPaid >= amount) {
                if (amountPaid > amount) {
                    System.out.printf("Payment successful. Change returned: $%.2f%n", (amountPaid - amount));
                } else {
                    System.out.println("Payment successful.");
                }
                return true;
            } else if (amountPaid == 0) {
                System.out.println("Payment cancelled.");
                return false;
            } else {
                System.out.println("Insufficient funds provided. Payment failed.");
                return false;
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Payment failed.");
            return false;
        }
    }
}
