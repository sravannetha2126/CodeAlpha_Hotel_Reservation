public class Reservation {
    private int reservationId;
    private String guestName;
    private int roomId;
    private int nights;
    private double totalAmount;
    private boolean isPaid;

    public Reservation(int reservationId, String guestName, int roomId, int nights, double totalAmount, boolean isPaid) {
        this.reservationId = reservationId;
        this.guestName = guestName;
        this.roomId = roomId;
        this.nights = nights;
        this.totalAmount = totalAmount;
        this.isPaid = isPaid;
    }

    public int getReservationId() { return reservationId; }
    public String getGuestName() { return guestName; }
    public int getRoomId() { return roomId; }
    public int getNights() { return nights; }
    public double getTotalAmount() { return totalAmount; }
    public boolean isPaid() { return isPaid; }

    public void setPaid(boolean paid) { isPaid = paid; }

    @Override
    public String toString() {
        return String.format("Res ID: %d | Guest: %-15s | Room ID: %d | Nights: %d | Total: $%.2f | Paid: %b",
                             reservationId, guestName, roomId, nights, totalAmount, isPaid);
    }

    // For file saving: CSV format
    public String toCSV() {
        return reservationId + "," + guestName + "," + roomId + "," + nights + "," + totalAmount + "," + isPaid;
    }
}
