public class Location implements java.io.Serializable {
    private static final long serialVersionUID = 1L;
    public static final int MAX_BUILDINGS = 3;

   private final int buildingNumber;
   private final int floorNumber;
   private final int roomNumber;
    public Location(int buildingNumber, int floorNumber, int roomNumber) {
// Invalid locations cannot be created in the first place or it prevents from creating.
    if (buildingNumber < 1 || buildingNumber > MAX_BUILDINGS) {
        throw new IllegalArgumentException(
            "Building number must be between 1 and " + MAX_BUILDINGS + ".");
    }

    if (floorNumber < 1) {
        throw new IllegalArgumentException("Floor number must be at least 1.");
    }

    if (roomNumber < 1) {
        throw new IllegalArgumentException("Room number must be at least 1.");
    }

    this.buildingNumber = buildingNumber;
    this.floorNumber = floorNumber;
    this.roomNumber = roomNumber;
}
    public int getBuildingNumber() {
        return buildingNumber;
    }

    public int getFloorNumber() {
        return floorNumber;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public boolean isValid() {
        if (buildingNumber < 1 || buildingNumber > MAX_BUILDINGS) {
            return false;
        }
        if (floorNumber < 1) {
            return false;
        }
        if (roomNumber < 1) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "Building " + twoDigits(buildingNumber)
                + ", Floor " + twoDigits(floorNumber)
                + ", Room " + twoDigits(roomNumber);
    }

    private String twoDigits(int number) {
        if (number < 10) {
            return "0" + number;
        }
        return "" + number;
    }
}
