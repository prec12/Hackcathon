import vehicle.InvalidVehicleData;
import vehicle.Vehicle;
import vehicle.Vehicle.Size;

public class ParkingSpot {
    private Boolean avaliable;
    private String licensePlate = null;
    private Vehicle.Size size;
    private int id;
    private String lotName;
    
    public String getLotName() {
    	return this.lotName;
    }
    
    public void setId(int id) throws InvalidSpotData {
        String rawInput = Integer.toString(id);
        if (rawInput.isEmpty()) {
            throw new InvalidSpotData("Spot ID cannot be empty");
        }
        this.id = id;
    }

    public int getId() {
        return this.id;
    }

    public Vehicle.Size getSize() {
        return size;
    }

    public void setSize(Vehicle.Size size) throws InvalidSpotData {
        if (size == null) {
            throw new InvalidSpotData("Spot size cannot be null");
        }
        this.size = size;
    }




    public ParkingSpot(Boolean avaliable, Size size, int id, String lotName) throws InvalidSpotData {
        String rawInput = Integer.toString(id);
        if (size == null) {
            throw new InvalidSpotData("Spot size cannot be null");
        }
        if (rawInput.isEmpty()) {
            throw new InvalidSpotData("Spot ID cannot be empty");
        }
        this.avaliable = avaliable;
        this.size = size;
        this.id = id;
        this.lotName = lotName;
    }

    public Boolean getAvaliable() {
        return avaliable;
    }

    public void setLicensePlate(String licensePlate) throws InvalidVehicleData {
        if (licensePlate.isEmpty()) {
            throw new InvalidVehicleData("License plate cannot be empty");
        }
        this.licensePlate = licensePlate;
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
