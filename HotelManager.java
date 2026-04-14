import java.util.ArrayList;
import java.util.List;

public class HotelManager {
    private List<Room> rooms;
    private List<Reservation> reservations;
    private int nextReservationId = 1;

    public HotelManager() {
        rooms = FileHandler.loadRooms();
        reservations = FileHandler.loadReservations();
        
        // Initialize Default rooms if none exist
        if (rooms.isEmpty()) {
            rooms.add(new Room(101, "Standard", 100.0, true));
            rooms.add(new Room(102, "Standard", 100.0, true));
            rooms.add(new Room(201, "Deluxe", 200.0, true));
            rooms.add(new Room(202, "Deluxe", 200.0, true));
            rooms.add(new Room(301, "Suite", 500.0, true));
            FileHandler.saveRooms(rooms);
        }

        // Determine the next reservation ID based on loaded data
        for (Reservation res : reservations) {
            if (res.getReservationId() >= nextReservationId) {
                nextReservationId = res.getReservationId() + 1;
            }
            // Also ensure the room is marked as unavailable if reserved
            Room reservedRoom = getRoomById(res.getRoomId());
            if (reservedRoom != null) {
                reservedRoom.setAvailable(false);
            }
        }
    }

    public List<Room> searchAvailableRooms(String category) {
        List<Room> available = new ArrayList<>();
        for (Room room : rooms) {
            if (room.isAvailable() && (category.equalsIgnoreCase("Any") || room.getCategory().equalsIgnoreCase(category))) {
                available.add(room);
            }
        }
        return available;
    }

    public void displayRooms(List<Room> roomList) {
        if (roomList.isEmpty()) {
            System.out.println("No matching rooms found.");
        } else {
            for (Room room : roomList) {
                System.out.println(room);
            }
        }
    }

    public Room getRoomById(int roomId) {
        for (Room room : rooms) {
            if (room.getRoomId() == roomId) {
                return room;
            }
        }
        return null;
    }

    public Reservation makeReservation(String guestName, int roomId, int nights, boolean isPaid) {
        Room room = getRoomById(roomId);
        if (room == null || !room.isAvailable()) {
            System.out.println("Room is not available or doesn't exist.");
            return null;
        }

        double totalAmount = room.getPricePerNight() * nights;
        Reservation newRes = new Reservation(nextReservationId++, guestName, roomId, nights, totalAmount, isPaid);
        reservations.add(newRes);
        room.setAvailable(false);

        // Save states
        FileHandler.saveRooms(rooms);
        FileHandler.saveReservations(reservations);

        System.out.println("Reservation Confirmed! Reservation ID: " + newRes.getReservationId());
        return newRes;
    }

    public void viewReservationDetails(int reservationId) {
        boolean found = false;
        for (Reservation res : reservations) {
            if (res.getReservationId() == reservationId) {
                System.out.println(res);
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("Reservation ID not found.");
        }
    }

    public void cancelReservation(int reservationId) {
        Reservation toCancel = null;
        for (Reservation res : reservations) {
            if (res.getReservationId() == reservationId) {
                toCancel = res;
                break;
            }
        }

        if (toCancel != null) {
            reservations.remove(toCancel);
            Room room = getRoomById(toCancel.getRoomId());
            if (room != null) {
                room.setAvailable(true);
            }
            // Save states
            FileHandler.saveRooms(rooms);
            FileHandler.saveReservations(reservations);
            System.out.println("Reservation " + reservationId + " has been successfully cancelled.");
        } else {
            System.out.println("Reservation ID not found.");
        }
    }

    public void displayAllReservations() {
        if (reservations.isEmpty()) {
            System.out.println("No active reservations.");
            return;
        }
        for (Reservation res : reservations) {
            System.out.println(res);
        }
    }
}
