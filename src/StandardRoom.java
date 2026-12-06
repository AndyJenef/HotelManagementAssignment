public class StandardRoom extends HotelRoom {

    private String bedType;
    private boolean hasBalcony;

    public StandardRoom(String roomNumber, int floorNumber,
                        double nightlyRate, boolean available,
                        String bedType, boolean hasBalcony) {

        super(roomNumber, floorNumber, nightlyRate, available);

        this.bedType = bedType;
        this.hasBalcony = hasBalcony;
    }

    public String getBedType() {
        return bedType;
    }

    public boolean hasBalcony() {
        return hasBalcony;
    }

    @Override
    public void displayRoomDetails() {
        super.displayRoomDetails();

        System.out.println("Bed Type: " + bedType);
        System.out.println("Has Balcony: " + hasBalcony);
    }
}