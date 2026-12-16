// Booking class stores the details of a booking made by a guest
public class Booking {

    private final String guestName;
    private final String roomType;
    private final int numberOfRooms;
    private final int nights;
    private final double price; // price per night for one room

    public Booking(String guestName, String roomType, int numberOfRooms, int nights, double price) {
        this.guestName = guestName;
        this.roomType = roomType;
        this.numberOfRooms = numberOfRooms;
        this.nights = nights;
        this.price = price;
    }

    // Worked out on request instead of stored, so it can never disagree with the other fields
    public double getTotalCost() {
        return numberOfRooms * nights * price;
    }

    public String getGuestName() {
        return guestName;
    }

    public String getRoomType() {
        return roomType;
    }

    public int getNumberOfRooms() {
        return numberOfRooms;
    }

    public int getNights() {
        return nights;
    }

    public double getPrice() {
        return price;
    }
}