import java.util.Scanner;

// Main Class    
public class HotelDigitalArtefact {

    public static void main(String[] args) {

        try (Scanner input = new Scanner(System.in)) {

            Hotel hotel = new Hotel();

            // Introduce the hotel and ask for user's name, and don't allow name to be empty
        System.out.println("Welcome to FM Hotel!");
        System.out.println("What is your name?");
        String name = input.nextLine();
        while (name.equals("")) {
            System.out.println("Please enter your name: ");
            name = input.nextLine();
        }

        // Select room type between standard and deluxe choices, doesn't allow for invalid input
    System.out.println("\nRoom Types:");
        System.out.println("What room would you like to book? ");
        System.out.println("1. Standard Room - £100 per night");
        System.out.println("2. Deluxe Room - £250 per night");

        int choice = getNumber(input, "Enter your room type: ", 1, 2);

        String roomType;

        if (choice == 1) {
            roomType = "Standard Room";
        
        } else {
            roomType = "Deluxe Room";
        
        }

        // Ask for booking information down below

        // Ask for number of rooms, maximum changes with the Hotel
        int numberOfRooms = getNumber(
            input, "How many rooms would you like to book? ", 1, hotel.getTotalRooms());

        // Ask for number of nights, maximum is 42 to avoid unrealistic bookings
        int nights = getNumber(input, "How many nights would you like to stay? ", 1, 42);

        // Allow the user to see the total cost before confirming the booking otherwise they may be surprised by the total cost
        System.out.println("You have selected " + numberOfRooms + " " + roomType + "(s) for " + nights + " night(s).");

        System.out.println("Let me calculate the total cost for you " + name + ", thank you for your patience.");


        // Create and confirm booking 
        Booking booking = hotel.makeBooking(name, roomType, numberOfRooms, nights);

        // Display booking information for user's ease
        if (booking != null) {

            System.out.println("\n==========Booking Confirmation==========");
            System.out.println("Guest name: " + booking.getGuestName());
            System.out.println("Room type: " + booking.getRoomType());
            System.out.println("Number of rooms: " + booking.getNumberOfRooms());
            System.out.println("Length of stay: " + booking.getNights() + " nights");
            System.out.println("Price per night: £" + booking.getPrice());
            System.out.println("Total cost: £" + booking.getTotalCost());

// Ask user if they are certain about the booking after hearing the total cost
System.out.print("Would you like to proceed with the booking? (yes/no): ");
        String proceed = input.nextLine().trim().toLowerCase();

        while (!proceed.equals("yes") && !proceed.equals("no")) {
            System.out.print("Please enter yes or no: ");
            proceed = input.nextLine().trim().toLowerCase();
        }
// If the user is not certain about the booking then we can cancel the booking and thank them for considering the FM Hotel initially
        if (proceed.equals("no")) {
            System.out.println("Booking cancelled. Thank you for considering FM Hotel.");
            return;

        }

// If the user decides they are certain to proceed with the booking then we can confirm the booking and thank them for their future stay
            System.out.println("Booking Successful!");
            System.out.println("I hope you enjoyed this process and I hope you enjoy your stay!");

            System.out.println("=======================================");

        } else {
            System.out.println("Sorry, there are not enough rooms available.");
            System.out.println("Please try a smaller number of rooms.");
        }

        input.close();
        }
    }

    // Simple hotel and booking model used by the application
    public static class Hotel {
        private int totalRooms = 20;

        public int getTotalRooms() {
            return totalRooms;
        }

        public Booking makeBooking(String guestName, String roomType, int numberOfRooms, int nights) {
            if (numberOfRooms > totalRooms) {
                return null;
            }

            int price;
            if (roomType.equals("Standard Room")) {
                price = 100;
            } else {
                price = 250;
            }

            totalRooms -= numberOfRooms;
            return new Booking(guestName, roomType, numberOfRooms, nights, price);
        }
    }

    public static class Booking {
        private final String guestName;
        private final String roomType;
        private final int numberOfRooms;
        private final int nights;
        private final int price;

        public Booking(String guestName, String roomType, int numberOfRooms, int nights, int price) {
            this.guestName = guestName;
            this.roomType = roomType;
            this.numberOfRooms = numberOfRooms;
            this.nights = nights;
            this.price = price;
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

        public int getPrice() {
            return price;
        }

        public int getTotalCost() {
            return price * numberOfRooms * nights;
        }
    }

    //Validates user input for number of rooms and nights
    public static int getNumber(Scanner input, String message, int min, int max) {

        while (true) {

            System.out.print(message);

            try {
                int number = Integer.parseInt(input.nextLine());

                if (number >= min && number <= max) {
                    return number;
                }

                System.out.println("Please enter a number between " + min + " and " + max + ".");


                }   catch (NumberFormatException e) {   
                    System.out.println("Invalid input. Please enter a valid number.");
            }
        }
        }
    }

        