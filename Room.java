public class Room {
    private int roomId;
    private String category;
    private double pricePerNight;
    private boolean isAvailable;

    public Room(int roomId, String category, double pricePerNight, boolean isAvailable) {
        this.roomId = roomId;
        this.category = category;
        this.pricePerNight = pricePerNight;
        this.isAvailable = isAvailable;
    }

    public int getRoomId() { return roomId; }
    public String getCategory() { return category; }
    public double getPricePerNight() { return pricePerNight; }
    public boolean isAvailable() { return isAvailable; }

    public void setAvailable(boolean available) { isAvailable = available; }

    @Override
    public String toString() {
        return String.format("Room ID: %d | Category: %-8s | Price: $%.2f/night | Available: %b",
                             roomId, category, pricePerNight, isAvailable);
    }
    
    // For file saving: CSV format
    public String toCSV() {
        return roomId + "," + category + "," + pricePerNight + "," + isAvailable;
    }
}
