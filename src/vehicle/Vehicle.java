package vehicle;

public class Vehicle {
	
	//true for parked, false for not parked
	//boolean parked = false;
	String plate;
	public enum Size{
		SMALL,
		MEDIUM,
		LARGE
	}
	private final Size vehicleSize;
	
	public Vehicle(String plate, String size) throws InvalidVehicleData {
		
		if(plate.isEmpty()) {
			throw new InvalidVehicleData("Vehicle plate cannot be empty");
		}
		plate.toUpperCase();
		this.plate = plate;
		
		size.toUpperCase();
		vehicleSize = convertStringToEnum(size);
		//this.parked = parked;
	}
	//public boolean getParkStatus() {
	//	return parked;
	//}
	
	private Size convertStringToEnum(String size) {
		try {
			return Size.valueOf(size); 
		}catch(IllegalArgumentException e) {
			System.out.println("Invalid vehicle size");
			return null;
		}
	}
	
	public Size getVehicleSize() {
		return vehicleSize;
	}
	
	public String getPlate() {
		return plate;
	}
	
	//public void setParkStatus(boolean parked) {
	//	this.parked = parked;
	//}
	
	public void setPlate(String plate) throws InvalidVehicleData {
		if(plate.isEmpty()) {
			throw new InvalidVehicleData("Vehicle plate cannot be empty");
		}
		plate.toUpperCase();
		this.plate=plate;
	}
	
	
	//public void printInfo() {
	//	System.out.println("License plate: " + plate + " is parked?: " + parked);
	//}
	
}
