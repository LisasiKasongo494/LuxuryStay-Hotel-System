package hotel.management;

import premium.guests.Guest;
import premium.guests.GuestManager;
import luxury.rooms.Room;
import luxury.rooms.RoomManager;

public class HotelManagementSystem {
    public static void main(String[] args) {
        // Initialize managers
        GuestManager guestManager = new GuestManager();
        RoomManager roomManager = new RoomManager();

        System.out.println("=== LUXURY STAY HOTEL MANAGEMENT SYSTEM ===\n");

        // Add some rooms
        System.out.println("1. Setting up room inventory:");
        roomManager.addRoom(new Room("101", "Deluxe Suite", 299.99));
        roomManager.addRoom(new Room("102", "Executive Suite", 199.99));
        roomManager.addRoom(new Room("201", "Presidential Suite", 499.99));
        roomManager.addRoom(new Room("301", "Penthouse Suite", 799.99));
        System.out.println();

        // Add some guests
        System.out.println("2. Registering guests:");
        guestManager.addGuest(new Guest("G001", "John Smith", "john.smith@email.com", "+1234567890"));
        guestManager.addGuest(new Guest("G002", "Emma Johnson", "emma.j@email.com", "+0987654321"));
        guestManager.addGuest(new Guest("G003", "Michael Brown", "m.brown@email.com", "+1122334455"));
        System.out.println();

        // Display all information
        System.out.println("3. Displaying all hotel information:");
        guestManager.displayAllGuests();
        System.out.println();
        roomManager.displayAllRooms();
        System.out.println();
        roomManager.displayAvailableRooms();

        System.out.println("4. Hotel Summary:");
        System.out.println("Hotel setup completed successfully!");
        System.out.println("All systems operational.");


        System.out.println("5. Testing guest retrieval:");
        Guest foundGuest = guestManager.getGuest("G002");
        if (foundGuest != null) {
            System.out.println("Found guest: " + foundGuest.getName() + " - " + foundGuest.getEmail());
        } else {
            System.out.println("Guest not found");
        }

        System.out.println("\n=== SYSTEM READY ===");
    }
}