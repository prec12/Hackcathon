import java.util.ArrayList;

import vehicle.Vehicle;

public class ParkingLot {
	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public int getId() {
		return id;
	}


	public void setId(int id) {
		this.id = id;
	}


	public ArrayList<ParkingSpot> getParkingSpots() {
		return ParkingSpots;
	}


	public void setParkingSpots(ArrayList<ParkingSpot> parkingSpots) {
		ParkingSpots = parkingSpots;
	}


	public String name;
	public int id;
	
	public ArrayList<ParkingSpot> ParkingSpots;
	
	
	public ArrayList<ParkingSpot> GetAvaliableSpots(Vehicle.Size size) {
		ArrayList<ParkingSpot> avaliableSpots = new ArrayList<ParkingSpot>();
		for (ParkingSpot parkingSpot : ParkingSpots) {
			if (parkingSpot.getAvaliable() && parkingSpot.getSize() == size) {
				avaliableSpots.add(parkingSpot);
			}
		}
		return avaliableSpots;
	}


	public ParkingLot(String name, int id, int smallSpotCount, int mediumSpotCount, int largeSpotCount) {
		this.name = name;
		this.id = id;
		
		ArrayList<ParkingSpot> parkingSpots = new ArrayList<ParkingSpot>();
		
		int spotId = 0;
		
		try {
			for (int i = 0; i < smallSpotCount; i++) {
				parkingSpots.add(new ParkingSpot(true, Vehicle.Size.SMALL, spotId, name));
				spotId ++;
			}
			for (int i = 0; i < mediumSpotCount; i++) {
				parkingSpots.add(new ParkingSpot(true, Vehicle.Size.MEDIUM, spotId, name));
				spotId ++;
			}
			for (int i = 0; i < largeSpotCount; i++) {
				parkingSpots.add(new ParkingSpot(true, Vehicle.Size.LARGE, spotId, name));
				spotId ++;
			}
			this.ParkingSpots = parkingSpots;
		} catch (Exception e) {
			System.out.println("Failed to create spot");
		}
	};
}