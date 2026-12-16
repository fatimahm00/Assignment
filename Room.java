// Room class represents a hotel room with its properties and booking status

public class Room {

    private final String roomType;
    private final double price;
    private boolean booked;

    public Room(String roomType, double price) {
        this.roomType = roomType;
        this.price = price;
        this.booked = false; // every room starts as free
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