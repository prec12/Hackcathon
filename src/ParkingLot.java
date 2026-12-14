import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Parkinglot {

	private final String name;
	private final List<ParkingSpot> spots = new ArrayList<>();
	private final Map<String, ParkingSpot> parkedCars = new HashMap<>();

	public Parkinglot(String name, int small, int medium, int large) {
		this.name = name;
		int id = 1;
		for (int i = 0; i < small; i++) spots.add(new ParkingSpot(id++, ParkingSpot.SpotType.SMALL));
		for (int i = 0; i < medium; i++) spots.add(new ParkingSpot(id++, ParkingSpot.SpotType.MEDIUM));
		for (int i = 0; i < large; i++) spots.add(new ParkingSpot(id++, ParkingSpot.SpotType.LARGE));
	}

	/** Parks in the smallest free spot that fits. Returns the spot, or null if none is available. */
	public ParkingSpot park(String plate, ParkingSpot.SpotType size) {
		if (parkedCars.containsKey(plate)) {
			System.out.println(plate + " is already parked.");
			return null;
		}
		for (ParkingSpot spot : spots) { // spots are ordered small -> large
			if (spot.canFit(size)) {
				spot.park(plate);
				parkedCars.put(plate, spot);
				return spot;
			}
		}
		return null;
	}

	/** Frees the spot used by this plate. Returns true if the car was found. */
	public boolean leave(String plate) {
		ParkingSpot spot = parkedCars.remove(plate);
		if (spot == null) return false;
		spot.leave();
		return true;
	}

	public ParkingSpot findCar(String plate) {
		return parkedCars.get(plate);
	}

	public int availableSpots() {
		int count = 0;
		for (ParkingSpot s : spots) if (s.isAvailable()) count++;
		return count;
	}

	public boolean isFull() {
		return availableSpots() == 0;
	}

	public void printStatus() {
		System.out.println("== " + name + ": " + availableSpots() + "/" + spots.size() + " free ==");
		for (ParkingSpot s : spots) System.out.println("  " + s);
	}
}
