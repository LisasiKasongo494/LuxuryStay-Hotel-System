package premium.guests;

/**
 * GuestManager class for guest operations
 * Author: Lisasi kasongo
 */

import java.util.ArrayList;
import java.util.List;

public class GuestManager {
    private List<Guest> guests;

    public GuestManager() {
        this.guests = new ArrayList<>();
    }

    public void addGuest(Guest guest) {
        guests.add(guest);
        System.out.println("Guest added: " + guest.getName());
    }

    public Guest getGuest(String guestId) {
        for (Guest guest : guests) {
            if (guest.getGuestId().equals(guestId)) {
                return guest;
            }
        }
        return null;
    }

    public void displayAllGuests() {
        System.out.println("=== ALL REGISTERED GUESTS ===");
        if (guests.isEmpty()) {
            System.out.println("No guests registered yet.");
        } else {
            for (Guest guest : guests) {
                System.out.println(guest);
            }
        }
        System.out.println("=============================");
    }
}