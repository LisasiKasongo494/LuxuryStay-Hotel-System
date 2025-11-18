package luxury.rooms;

/**
 * RoomManager class for room operations
 * Author: Lisasi Kasongo
 */

import java.util.ArrayList;
import java.util.List;

public class RoomManager {
    private List<Room> rooms;

    public RoomManager() {
        this.rooms = new ArrayList<>();
    }

    public void addRoom(Room room) {
        rooms.add(room);
        System.out.println("Room added: " + room.getRoomNumber());
    }

    public void displayAvailableRooms() {
        System.out.println("=== AVAILABLE ROOMS ===");
        boolean foundAvailable = false;
        for (Room room : rooms) {
            if (room.isAvailable()) {
                System.out.println(room);
                foundAvailable = true;
            }
        }
        if (!foundAvailable) {
            System.out.println("No available rooms at the moment.");
        }
        System.out.println("=======================");
    }

    public void displayAllRooms() {
        System.out.println("=== ALL ROOMS ===");
        if (rooms.isEmpty()) {
            System.out.println("No rooms in inventory.");
        } else {
            for (Room room : rooms) {
                System.out.println(room);
            }
        }
        System.out.println("==================");
    }
}