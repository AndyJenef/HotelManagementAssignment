public class Suite extends HotelRoom {

    private int numberOfBedrooms;
    private boolean hasKitchen;

    public Suite(String roomNumber, int floorNumber,
                 double nightlyRate, boolean available,
                 int numberOfBedrooms, boolean hasKitchen) {

        super(roomNumber, floorNumber, nightlyRate, available);

        this.numberOfBedrooms = numberOfBedrooms;
        this.hasKitchen = hasKitchen;
    }

    public int getNumberOfBedrooms() {
        return numberOfBedrooms;
    }

    public boolean hasKitchen() {
        return hasKitchen;
    }

    @Override
    public void displayRoomDetails() {
        super.displayRoomDetails();

        System.out.println("Number of Bedrooms: " + numberOfBedrooms);
        System.out.println("Has Kitchen: " + hasKitchen);
    }

    public double calculateServiceCharge() {
        return getNightlyRate() * 0.10;
    }
}