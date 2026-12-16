public class Hotel {

public static class Room {
    private final String roomType;
    private final double price;
    private boolean booked;

    public Room(String roomType, double price) {
        this.roomType = roomType;
        this.price = price;
        this.booked = false;
    }

    public String getRoomType() {
        return roomType;
    }

    public double getPrice() {
        return price;
    }

    public boolean isBooked() {
        return booked;
    }

    public void bookRoom() {
        booked = true;
    }
}

public static class Booking {
    private final String guestName;
    private final String roomType;
    private final int quantity;
    private final int nights;
    private final double price;

    public Booking(String guestName, String roomType, int quantity, int nights, double price) {
        this.guestName = guestName;
        this.roomType = roomType;
        this.quantity = quantity;
        this.nights = nights;
        this.price = price;
    }

    public String getGuestName() {
        return guestName;
    }

    public String getRoomType() {
        return roomType;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getNights() {
        return nights;
    }

    public double getPrice() {
        return price;
    }
}

private final Room[] rooms;

public Hotel() {

    // Named variables so the room counts are only written once
    int standardRooms = 90;
    int deluxeRooms = 60;

    rooms = new Room[standardRooms + deluxeRooms];

    // The first 90 slots are standard rooms
    for (int i = 0; i < standardRooms; i++) {
        rooms[i] = new Room("Standard Room", 100);
    }

    // The next remaining slots are deluxe rooms
    for (int i = standardRooms; i < rooms.length; i++) {
        rooms[i] = new Room("Deluxe Room", 250);
    }
}

// Lets other classes ask how many rooms exist without hard-coding the number
public int getTotalRooms() {
    return rooms.length;
}

// Check if enough rooms are available for booking
// Comes null if there is not enough rooms
// Price is taken from the room type

public Booking makeBooking(String guestName, String roomType, int quantity, int nights) {

    int available = 0;
    double price = 0;

    for (Room room : rooms) {
        if (room.getRoomType().equals(roomType) && !room.isBooked()) {
            available++;
            price = room.getPrice();
        }
    }

    if (available < quantity) {
        return null;
    }

    // Book rooms second time
    int allocated = 0;

    for (Room room : rooms) {
        if (room.getRoomType().equals(roomType) && !room.isBooked()) {
            room.bookRoom();
            allocated++;
            if (allocated == quantity) {
                break;
            }
        }
    }

    return new Booking(guestName, roomType, quantity, nights, price);
}

}
