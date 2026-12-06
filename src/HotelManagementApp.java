import java.util.ArrayList;

public class HotelManagementApp {

    public static void main(String[] args) {

        // Create two standard rooms
        StandardRoom room1 = new StandardRoom(
            "101", 1, 250.00, true, "Queen", true
        );

        StandardRoom room2 = new StandardRoom(
            "102", 1, 200.00, true, "Single", false
        );

        // Create two suites
        Suite suite1 = new Suite(
            "201", 2, 600.00, true, 2, true
        );

        Suite suite2 = new Suite(
            "202", 2, 800.00, true, 3, true
        );

        // Store all rooms using HotelRoom references
        ArrayList<HotelRoom> rooms = new ArrayList<>();

        rooms.add(room1);
        rooms.add(room2);
        rooms.add(suite1);
        rooms.add(suite2);

        // Display details of all rooms
        System.out.println("===== HOTEL ROOM DETAILS =====");

        for (HotelRoom room : rooms) {
            room.displayRoomDetails();
            System.out.println("-------------------------");
        }

        // Calculate accommodation costs
        System.out.println("\n===== BOOKING COSTS =====");

        System.out.println("Room 101 for 2 nights: GH₵"
            + room1.calculateBookingCost(2));

        System.out.println("Room 102 for 4 nights: GH₵"
            + room2.calculateBookingCost(4));

        System.out.println("Suite 201 for 3 nights: GH₵"
            + suite1.calculateBookingCost(3));

        System.out.println("Suite 202 for 5 nights: GH₵"
            + suite2.calculateBookingCost(5));

        // Calculate service charges for suites
        System.out.println("\n===== SUITE SERVICE CHARGES =====");

        System.out.println("Suite 201 service charge: GH₵"
            + suite1.calculateServiceCharge());

        System.out.println("Suite 202 service charge: GH₵"
            + suite2.calculateServiceCharge());

        // Book a room
        System.out.println("\n===== ROOM BOOKING =====");

        bookRoom(room1);

        // Attempt to book the same room again
        bookRoom(room1);

        // Display updated availability
        System.out.println("\nRoom 101 available: "
            + room1.isAvailable());
    }

    public static void bookRoom(HotelRoom room) {

        if (room.isAvailable()) {

            System.out.println("Booking successful for room "
                + room.getRoomNumber());

            room.setAvailability(false);

        } else {

            System.out.println("Sorry, room "
                + room.getRoomNumber()
                + " is not available.");
        }
    }
}