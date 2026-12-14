package vehicle;

public class Vehicle {
	
	//true for parked, false for not parked
	boolean parked = false;
	String plate;
	public Vehicle(String plate,boolean parked) {
		this.plate = plate;
		this.parked = parked;
	}
	public boolean getParkStatus() {
		return parked;
	}
	public String getPlate() {
		return plate;
	}
	
	public void setParkStatus(boolean parked) {
		this.parked = parked;
	}
	
	public void setPlate(String plate) {
		this.plate=plate;
	}
	public enum Size{
		SMALL,
		MEDIUM,
		LARGE
	}
	public void printInfo() {
		System.out.println("License plate: " + plate + " is parked?: " + parked);
	}
	
}
