public class ParkingSystem {

	public static void main(String[] args) {
		Parkinglot lot = new Parkinglot("Main Lot", 2, 2, 1);

		System.out.println("Parked: " + lot.park("ABC-123", ParkingSpot.SpotType.SMALL));
		System.out.println("Parked: " + lot.park("TRK-999", ParkingSpot.SpotType.LARGE));
		System.out.println("Parked: " + lot.park("SUV-456", ParkingSpot.SpotType.MEDIUM));
		System.out.println("Parked: " + lot.park("BUS-001", ParkingSpot.SpotType.LARGE)); // null: no large spot left
		lot.printStatus();

		System.out.println("ABC-123 left: " + lot.leave("ABC-123"));
		System.out.println("Where is SUV-456? " + lot.findCar("SUV-456"));
		lot.printStatus();
	}
}
