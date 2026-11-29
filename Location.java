public class Location {
    public static final int MAX_BUILDINGS = 3;

    private int buildingNumber;
    private int floorNumber;
    private int roomNumber;

    public Location(int buildingNumber, int floorNumber, int roomNumber) {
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
