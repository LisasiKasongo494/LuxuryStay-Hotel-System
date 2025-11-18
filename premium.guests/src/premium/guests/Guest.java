package premium.guests;

public class Guest {
    private String guestId;
    private String name;
    private String email;
    private String phone;

    public Guest(String guestId, String name, String email, String phone) {
        this.guestId = guestId;
        this.name = name;
        this.email = email;
        this.phone = phone;
    }

    // Getters
    public String getGuestId() { return guestId; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }

    @Override
    public String toString() {
        return "Guest ID: " + guestId + " | Name: " + name + " | Email: " + email + " | Phone: " + phone;
    }

    public boolean isValidGuest() {
        return guestId != null && !guestId.isEmpty() &&
                name != null && !name.isEmpty() &&
                email != null && email.contains("@");
    }
}