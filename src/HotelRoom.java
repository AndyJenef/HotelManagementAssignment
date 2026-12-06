
public class HotelRoom {

    private String roomNumber;
    private int floorNumber;
    private double nightlyRate;
    private boolean available;

    public HotelRoom(String roomNumber, int floorNumber,
                     double nightlyRate, boolean available) {

        if (nightlyRate <= 0) {
            throw new IllegalArgumentException(
                "Nightly rate must be greater than zero."
            );
        }

        this.roomNumber = roomNumber;
        this.floorNumber = floorNumber;
        this.nightlyRate = nightlyRate;
        this.available = available;
    }

    public String getRoomNumber() {
        return roomNumber;
    }

    public int getFloorNumber() {
        return floorNumber;
    }

    public double getNightlyRate() {
        return nightlyRate;
    }

    public boolean isAvailable() {
        return available;
    }

    public void displayRoomDetails() {
        System.out.println("Room Number: " + roomNumber);
        System.out.println("Floor Number: " + floorNumber);
        System.out.println("Nightly Rate: GH₵" + nightlyRate);
        System.out.println("Available: " + available);
    }

    public double calculateBookingCost(int nights) {
        if (nights <= 0) {
            throw new IllegalArgumentException(
                "Number of nights must be greater than zero."
            );
        }

        return nightlyRate * nights;
    }

    public void setAvailability(boolean status) {
        this.available = status;
    }
}
