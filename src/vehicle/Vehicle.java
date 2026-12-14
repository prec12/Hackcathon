package vehicle;

public class Vehicle {
	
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
	
	
	public void setPlate(String plate) throws InvalidVehicleData {
		if(plate.isEmpty()) {
			throw new InvalidVehicleData("Vehicle plate cannot be empty");
		}
		plate.toUpperCase();
		this.plate=plate;
	}
	
}
