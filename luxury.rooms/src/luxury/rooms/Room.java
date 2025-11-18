package luxury.rooms;

public class Room {
    private String roomNumber;
    private String roomType;
    private double price;
    private boolean available;

    public Room(String roomNumber, String roomType, double price) {
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.price = price;
        this.available = true;
    }

    // Getters
    public String getRoomNumber() { return roomNumber; }
    public String getRoomType() { return roomType; }
    public double getPrice() { return price; }
    public boolean isAvailable() { return available; }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    @Override
    public String toString() {
        String status = available ? "AVAILABLE" : "OCCUPIED";
        return "Room: " + roomNumber + " | Type: " + roomType + " | Price: $" + price + " | Status: " + status;
    }

    public boolean isValidRoom() {
        return roomNumber != null && !roomNumber.isEmpty() &&
                roomType != null && !roomType.isEmpty() &&
                price > 0;
    }
}