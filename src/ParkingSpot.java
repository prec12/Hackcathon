import vehicle.Vehicle;
import vehicle.Vehicle.Size;

public class ParkingSpot {
	private Boolean avaliable;
	private String licensePlate = null;
	private Vehicle.Size size;
	
	public Vehicle.Size getSize() {
		return size;
	}

	public void setSize(Vehicle.Size size) {
		this.size = size;
	}

	public Boolean getAvaliable() {
		return avaliable;
	}

	public void setAvaliable(Boolean avaliable) {
		this.avaliable = avaliable;
	}

	public ParkingSpot(Boolean avaliable, Size size) {
		this.avaliable = avaliable;
		this.size = size;
	}

	public String getLicensePlate() {
		return licensePlate;
	}

	public void setLicensePlate(String licensePlate) {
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
