import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        HotelManager hotelManager = new HotelManager();
        boolean running = true;

        System.out.println("=====================================");
        System.out.println("  Welcome to the Hotel Reservation  ");
        System.out.println("              System                ");
        System.out.println("=====================================");

        while (running) {
            System.out.println("\n--- Main Menu ---");
            System.out.println("1. Search Available Rooms");
            System.out.println("2. Make a Reservation");
            System.out.println("3. View Reservation Details");
            System.out.println("4. Cancel a Reservation");
            System.out.println("5. View All Reservations (Admin)");
            System.out.println("6. Exit");
            System.out.print("Please enter your choice (1-6): ");

            String input = scanner.nextLine();
            int choice;
            try {
                choice = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number.");
                continue;
            }

            switch (choice) {
                case 1:
                    searchRooms(hotelManager, scanner);
                    break;
                case 2:
                    makeReservation(hotelManager, scanner);
                    break;
                case 3:
                    viewDetails(hotelManager, scanner);
                    break;
                case 4:
                    cancelReservation(hotelManager, scanner);
                    break;
                case 5:
                    hotelManager.displayAllReservations();
                    break;
                case 6:
                    running = false;
                    System.out.println("Thank you for using the Hotel Reservation System. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please select 1-6.");
            }
        }
        scanner.close();
    }

    private static void searchRooms(HotelManager manager, Scanner scanner) {
        System.out.println("\n--- Search Rooms ---");
        System.out.println("Categories: Standard, Deluxe, Suite, Any");
        System.out.print("Enter room category: ");
        String category = scanner.nextLine();
        
        List<Room> available = manager.searchAvailableRooms(category);
        System.out.println("\n--- Available Rooms ---");
        manager.displayRooms(available);
    }

    private static void makeReservation(HotelManager manager, Scanner scanner) {
        System.out.println("\n--- Make a Reservation ---");
        System.out.print("Enter Guest Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Room ID to book: ");
        int roomId;
        try {
            roomId = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid Room ID.");
            return;
        }

        Room room = manager.getRoomById(roomId);
        if (room == null || !room.isAvailable()) {
            System.out.println("Room doesn't exist or is not available.");
            return;
        }

        System.out.print("Enter number of nights: ");
        int nights;
        try {
            nights = Integer.parseInt(scanner.nextLine());
            if (nights <= 0) throw new NumberFormatException();
        } catch (NumberFormatException e) {
            System.out.println("Invalid number of nights.");
            return;
        }

        double totalAmount = room.getPricePerNight() * nights;
        
        // Proceed to payment
        boolean isPaid = PaymentProcessor.processPayment(totalAmount, scanner);
        
        if (isPaid) {
            manager.makeReservation(name, roomId, nights, isPaid);
        } else {
            System.out.println("Reservation failed due to incomplete payment.");
        }
    }

    private static void viewDetails(HotelManager manager, Scanner scanner) {
        System.out.print("\nEnter Reservation ID to view: ");
        try {
            int resId = Integer.parseInt(scanner.nextLine());
            manager.viewReservationDetails(resId);
        } catch (NumberFormatException e) {
            System.out.println("Invalid Reservation ID format.");
        }
    }

    private static void cancelReservation(HotelManager manager, Scanner scanner) {
        System.out.print("\nEnter Reservation ID to cancel: ");
        try {
            int resId = Integer.parseInt(scanner.nextLine());
            manager.cancelReservation(resId);
        } catch (NumberFormatException e) {
            System.out.println("Invalid Reservation ID format.");
        }
    }
}
