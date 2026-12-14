import vehicle.Vehicle;
import vehicle.Vehicle.Size;

public class ParkingSpot {
    private Boolean avaliable;
    private String licensePlate = null;
    private Vehicle.Size size;
    private int id = 0;

    public void setId(int id) {
        this.id = id;
    }

    public int getId() {
        return this.id;
    }

    public Vehicle.Size getSize() {
        return size;
    }

    public void setSize(Vehicle.Size size) {
        this.size = size;
    }

    public Boolean getAvaliable() {
        return avaliable;
    }

    public enum SpotType {
        SMALL, MEDIUM, LARGE
    }

    public ParkingSpot(Boolean avaliable, Size size, int id) {
        this.avaliable = avaliable;
        this.size = size;
        this.id = id;
    }

    public String getLicensePlate() {
        return licensePlate;
    }

    public ParkingSpot(int id, SpotType type) {
        this.id = id;
        this.type = type;
    }

    public void EnterSpot(Vehicle vehicle) {
        this.avaliable = false;
        this.licensePlate = vehicle.getPlate();
    }

    public void ExitSpot() {
        this.avaliable = true;
        this.licensePlate = null;
    }
}
