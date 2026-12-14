public class ParkingSpot {

    public enum SpotType {
        SMALL, MEDIUM, LARGE
    }

    private final int id;
    private final SpotType type;
    private String licensePlate;

    public ParkingSpot(int id, SpotType type) {
        this.id = id;
        this.type = type;
    }

    public int getId() {
        return id;
    }

    public SpotType getType() {
        return type;
    }

    public String getLicensePlate() {
        return licensePlate;
    }

    public boolean isAvailable() {
        return licensePlate == null;
    }

    public boolean canFit(SpotType vehicleSize) {
        return isAvailable() && type.ordinal() >= vehicleSize.ordinal();
    }

    public boolean park(String plate) {
        if (!isAvailable())
            return false;
        licensePlate = plate;
        return true;
    }

    public String leave() {
        String plate = licensePlate;
        licensePlate = null;
        return plate;
    }

    @Override
    public String toString() {
        return "Spot " + id + " [" + type + "] " + (isAvailable() ? "available" : "occupied by " + licensePlate);
    }
}
